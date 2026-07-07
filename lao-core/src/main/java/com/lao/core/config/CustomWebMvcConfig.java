package com.lao.core.config;

import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.lao.core.enums.CommonErrorCode;
import com.lao.core.exception.core.ValidationException;
import com.lao.core.exception.domain.FieldValidationException;
import com.lao.core.restful.response.wrapper.FieldError;
import com.lao.core.util.StringUtils;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.MethodParameter;
import org.springframework.core.convert.converter.Converter;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableHandlerMethodArgumentResolver;
import org.springframework.data.web.SortArgumentResolver;
import org.springframework.format.Formatter;
import org.springframework.format.FormatterRegistry;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Slf4j
@Configuration
@RequiredArgsConstructor
class CustomWebMvcConfig implements WebMvcConfigurer {

  private final CustomStringDeserializer customStringDeserializer;
  private final CustomStringFormatter customStringFormatter;
  private final SortArgumentResolver sortResolver;

  @SuppressWarnings("rawtypes")
  private final List<Converter> converters;

  @Value("${spring.data.web.pageable.default-page-size:10}")
  private int defaultPageSize;

  @Value("${spring.data.web.pageable.max-page-size:2000}")
  private int maxPageSize;

  @Override
  public void extendMessageConverters(final List<HttpMessageConverter<?>> converters) {
    converters.add(mappingJackson2HttpMessageConverter());
  }

  @Override
  public void addFormatters(FormatterRegistry registry) {
    registry.addFormatterForFieldType(String.class, customStringFormatter);
    converters.forEach(registry::addConverter);
  }

  @Override
  public void addArgumentResolvers(List<HandlerMethodArgumentResolver> argumentResolvers) {
    PageableHandlerMethodArgumentResolver resolver = new PageableHandlerMethodArgumentResolver() {

      @NonNull
      @Override
      public Pageable resolveArgument(
          @NonNull MethodParameter methodParameter,
          @Nullable ModelAndViewContainer mavContainer,
          NativeWebRequest webRequest,
          @Nullable WebDataBinderFactory binderFactory
      ) {
        String page = webRequest.getParameter(getParameterNameToUse(
            getPageParameterName(),
            methodParameter
        ));
        String pageSize = webRequest.getParameter(getParameterNameToUse(
            getSizeParameterName(),
            methodParameter
        ));

        // Soft Validate && reassign trimmed values
        page = checkInvalidPagableValue(page, "page");
        pageSize = checkInvalidPagableValue(pageSize, "size");

        // Check offset > Integer.MAX_VALUE.
        val fallbackPage = StringUtils.isBlank(page) ? "0" : page;
        val fallbackPageSize = StringUtils.isBlank(pageSize)
            ? String.valueOf(defaultPageSize)
            : pageSize;
        checkInvalidPagableValue(
            String.valueOf(Integer.parseInt(fallbackPage) * Integer.parseInt(fallbackPageSize)),
            "page*size"
        );

        // After that, the default resolveArgument will take care the rest of the validation process.
        Sort sort = sortResolver.resolveArgument(
            methodParameter,
            mavContainer,
            webRequest,
            binderFactory
        );
        Pageable pageable = getPageable(methodParameter, page, pageSize);
        if (!sort.isSorted()) {
          return pageable;
        }
        return pageable.isPaged()
            ? PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), sort)
            : Pageable.unpaged(sort);
      }
    };

    resolver.setMaxPageSize(maxPageSize);
    resolver.setFallbackPageable(PageRequest.of(0, defaultPageSize));
    argumentResolvers.add(resolver);
  }

  private String checkInvalidPagableValue(String number, String field) {
    if (Objects.isNull(number) || number.isEmpty() || number.trim().isEmpty()) {
      return null;
    }

    try {
      int value = Integer.parseInt(number.trim());
      if (value < 0) {
        throw new ValidationException(CommonErrorCode.INVALID_FORMAT.getKey(), field);
      }
      return number.trim();
    } catch (NumberFormatException e) {
      throw new ValidationException(CommonErrorCode.INVALID_FORMAT.getKey(), field);
    }
  }

  public static boolean isFieldNullableOrAllowEmpty(Class<?> activeView, String fieldName) {
    try {
      if(Objects.isNull(activeView)) return false;
      Field field = activeView.getDeclaredField(fieldName);
      return field.isAnnotationPresent(Nullable.class);
    } catch (NoSuchFieldException e) {
      return false; // Return false if the field is not found
    }
  }

  @Bean
  @Primary
  ObjectMapper objectMapper() {
    val jsonMapperBuilder = JsonMapper.builder();
    jsonMapperBuilder.disable(MapperFeature.ALLOW_COERCION_OF_SCALARS);
    jsonMapperBuilder.enable(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS);
    val jsonMapper = jsonMapperBuilder.build();

    return jsonMapper
        .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
        .configure(DeserializationFeature.ACCEPT_FLOAT_AS_INT, false)
        .registerModule(new JavaTimeModule())
        .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)
        .configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false)
        .setSerializationInclusion(Include.NON_NULL);
  }

  @Bean
  MappingJackson2HttpMessageConverter mappingJackson2HttpMessageConverter() {
    val mapper = objectMapper();
    val simpleModule = new SimpleModule();
    simpleModule.addDeserializer(String.class, customStringDeserializer);
    mapper.registerModule(simpleModule);
    val converter = new MappingJackson2HttpMessageConverter();
    converter.setObjectMapper(mapper);
    return converter;
  }

  @Service
  static class CustomStringDeserializer extends StdDeserializer<String> {

    private final transient ApplicationProperties applicationProperties;

    protected CustomStringDeserializer(ApplicationProperties applicationProperties) {
      super(String.class);
      this.applicationProperties = applicationProperties;
    }

    @Override
    public String deserialize(JsonParser p, DeserializationContext context) throws IOException {
      val text = p.getText();

      //check anotation
      val parsingContext = p.getParsingContext();
      val fieldName = parsingContext.hasCurrentName()
              ? parsingContext.getCurrentName()
              : parsingContext.getParent().getCurrentName();
      if (Objects.isNull(fieldName)) {
        throw new FieldValidationException(FieldError.of("unknown", CommonErrorCode.INVALID_FORMAT));
      }

      Class<?> targetClass = context.getActiveView();
      if (Objects.isNull(targetClass)) {
        Object currentObject = p.currentValue();
        if (Objects.nonNull(currentObject)) {
          targetClass = currentObject.getClass();
        }
      }

      if (isFieldNullableOrAllowEmpty(targetClass, fieldName)) {
        return Optional.ofNullable(text).map(String::strip).orElse(null);
      }

      if (applicationProperties.isAllowUnicode() || !StringUtils.containsAnyNonUnicode(text)) {
        String trimmedText = Optional.ofNullable(text).map(String::strip).orElse(null);
        if (trimmedText == null || trimmedText.isEmpty()) {
          throw new FieldValidationException(FieldError.of(fieldName, CommonErrorCode.INVALID_FORMAT));
        }
        return trimmedText;
      }

      throw new FieldValidationException(FieldError.of(fieldName, CommonErrorCode.INVALID_FORMAT));
    }
  }

  @Component
  static class CustomStringFormatter implements Formatter<String> {

    @NonNull
    @Override
    public String parse(@NonNull String text, @NonNull Locale locale) {
      return text.strip();
    }

    @NonNull
    @Override
    public String print(@NonNull String object, @NonNull Locale locale) {
      return object;
    }
  }
}
