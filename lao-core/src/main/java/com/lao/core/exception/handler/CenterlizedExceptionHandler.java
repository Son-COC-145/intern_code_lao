package com.lao.core.exception.handler;

import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.fasterxml.jackson.databind.exc.UnrecognizedPropertyException;
import com.lao.core.enums.CommonErrorCode;
import com.lao.core.exception.app.FatalException;
import com.lao.core.exception.app.ServiceExchangeException;
import com.lao.core.exception.core.DomainException;
import com.lao.core.exception.core.PreconditionException;
import com.lao.core.exception.core.ValidationException;
import com.lao.core.exception.domain.*;
import com.lao.core.restful.response.wrapper.BaseResponse;
import com.lao.core.restful.response.wrapper.FieldViolation;
import com.lao.core.service.I18nService;
import com.lao.core.util.CollectionUtils;
import com.lao.core.util.StreamUtils;
import com.lao.core.util.legacy.Constants;
import feign.FeignException;
import feign.RetryableException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.Comparator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.concurrent.CompletionException;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.validator.internal.engine.ConstraintViolationImpl;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageConversionException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.web.firewall.RequestRejectedException;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@Slf4j
@Order(Ordered.HIGHEST_PRECEDENCE)
@RestControllerAdvice
@RequiredArgsConstructor
public class CenterlizedExceptionHandler {

  private final I18nService i18n;

  /*
   * TODO
   * java.lang.IllegalArgumentException
   * */

  ////////////////////////////
  ///// SYSTEM EXCEPTION /////
  ////////////////////////////

  @ResponseBody
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  @ExceptionHandler(value = Exception.class)
  BaseResponse<Void> handleException(final Exception exception) {
    log.error(exception.getMessage(), exception);
    return BaseResponse.fail(i18n.get(CommonErrorCode.SOMETHING_WENT_WRONG.getKey()));
  }

  @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
  public ResponseEntity<String> handleHttpRequestMethodNotSupported(HttpRequestMethodNotSupportedException ex) {
    return new ResponseEntity<>(ex.getMessage(), HttpStatus.METHOD_NOT_ALLOWED);
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(value = UnrecognizedPropertyException.class)
  BaseResponse<Void> handleException(final UnrecognizedPropertyException exception) {
    log.error(exception.getMessage(), exception);
    return BaseResponse.fail(
        List.of(FieldViolation.of(
                exception.getPropertyName(),
                i18n.get(CommonErrorCode.UNRECOGNIZED_FIELD)
            )
        )
    );
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(value = CompletionException.class)
  BaseResponse<Void> handleCompletionException(final CompletionException exception) {
    if (exception.getCause() instanceof FieldValidationException fieldValidationException) {
      return handleException(fieldValidationException);
    }
    if (exception.getCause() instanceof DomainException domainException) {
      return handleException(domainException);
    }
    return handleException((Exception) exception.getCause());
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(value = HttpMessageNotReadableException.class)
  BaseResponse<Void> handleException(final HttpMessageNotReadableException exception) {
    val rootCause = exception.getRootCause();
    val cause = exception.getCause();

    if (cause instanceof JsonMappingException vie) {
      // ValueInstantiationException
      // MismatchedInputException
      // InvalidFormatException
      return handleException(vie);
    }
    if (rootCause instanceof FieldValidationException fve) {
      return handleException(fve);
    }
    if (rootCause instanceof UnrecognizedPropertyException upx) {
      return handleException(upx);
    }
    if (rootCause instanceof IllegalArgumentException iae) {
      return handleException(iae);
    }

    if (rootCause instanceof InvalidFormatException ife
        && CollectionUtils.isNotEmpty(ife.getPath())) {
      val errorPath = ife.getPath().stream().map(path -> {
        if (StringUtils.isBlank(path.getFieldName()) && path.getIndex() >= 0) {
          return "[" + path.getIndex() + "]";
        }
        return path.getFieldName();
      }).collect(Collectors.joining("."));

      return BaseResponse.fail(List.of(FieldViolation.of(
          errorPath,
          i18n.get(CommonErrorCode.INVALID_FORMAT.getKey())
      )));
    }

    log.error(exception.getMessage(), exception);
    return BaseResponse.fail(i18n.get(CommonErrorCode.INVALID_FORMAT.getKey()));
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(value = MethodArgumentTypeMismatchException.class)
  BaseResponse<Void> handleException(final MethodArgumentTypeMismatchException exception) {
    log.error(exception.getMessage(), exception);
    return BaseResponse.fail(
        i18n.get(CommonErrorCode.INVALID_FORMAT.getKey()),
        exception.getPropertyName()
    );
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(value = MissingPathVariableException.class)
  BaseResponse<Void> handleException(final MissingPathVariableException exception) {
    log.error(exception.getMessage(), exception);
    return BaseResponse.fail(
        i18n.get(CommonErrorCode.INVALID_FORMAT.getKey()),
        exception.getVariableName()
    );
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(value = MissingServletRequestParameterException.class)
  BaseResponse<Void> handleException(final MissingServletRequestParameterException exception) {
    log.error(exception.getMessage(), exception);
    return BaseResponse.fail(
        i18n.get(CommonErrorCode.MISSING_PARAMETER, exception.getParameterName()),
        exception.getParameterName()
    );
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(value = BindException.class)
  BaseResponse<Void> handleException(final BindException exception) {
    log.error(exception.getMessage(), exception);
    val violations = exception.getFieldErrors()
        .stream()
        .map(v -> FieldViolation.builder()
            .field(v.getField())
            .description(v.getDefaultMessage())
            .build())
        .toList();
    return BaseResponse.fail(violations);
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(value = jakarta.validation.ValidationException.class)
  BaseResponse<Void> handleException(final jakarta.validation.ValidationException exception) {
    log.error(exception.getMessage(), exception);
    return BaseResponse.fail(exception.getMessage());
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(value = MethodArgumentNotValidException.class)
  BaseResponse<Void> handleException(final MethodArgumentNotValidException exception) {
    log.error(exception.getMessage(), exception);
    val sortTemplate = List.of(
        NotNull.class.getSimpleName(),
        NotBlank.class.getSimpleName(),
        NotEmpty.class.getSimpleName()
    );

    val violations = exception.getFieldErrors()
        .stream()
        .sorted(Comparator.comparing(
            fieldError -> sortTemplate.indexOf(fieldError.getCode()),
            Comparator.reverseOrder()
        ))
        .filter(StreamUtils.distinctBy(FieldError::getField))
        .map(v -> FieldViolation.builder()
            .field(v.getField())
            .description(Optional
                .ofNullable(Optional
                    .ofNullable(i18n.get(v.getDefaultMessage()))
                    .orElse(i18n.get(v.getCode())))
                .orElse(v.getDefaultMessage()))
            .build())
        .toList();

    return BaseResponse.fail(violations);
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(value = HttpMessageConversionException.class)
  BaseResponse<Void> handleException(final HttpMessageConversionException exception) {
    log.error(exception.getClass().getSimpleName(), exception);
    return BaseResponse.fail(i18n.get(CommonErrorCode.INVALID_PARAMETER.getKey()));
  }

  @ResponseBody
  @ExceptionHandler(value = ConstraintViolationException.class)
  ResponseEntity<BaseResponse<Void>> handleException(final ConstraintViolationException exception) {
    log.error(exception.getMessage(), exception);
    if (exception.getConstraintViolations().stream()
        .anyMatch(this::checkPermissionDenied)) {
      return new ResponseEntity<>(
          BaseResponse.fail(i18n.get(CommonErrorCode.INVALID_FORMAT.getKey())),
          HttpStatus.UNAUTHORIZED
      );
    }
    return new ResponseEntity<>(
        BaseResponse.fail(getFieldViolations(exception)),
        HttpStatus.BAD_REQUEST
    );
  }

  @ResponseBody
  @ExceptionHandler(value = NoResourceFoundException.class)
  ResponseEntity<BaseResponse<Void>> handleException(final NoResourceFoundException exception) {
    log.error(exception.getMessage(), exception);
    return new ResponseEntity<>(
        BaseResponse.fail(i18n.get(CommonErrorCode.RESOURCE_NOT_FOUND.getKey())),
        HttpStatus.NOT_FOUND
    );
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(value = IllegalArgumentException.class)
  BaseResponse<Void> handleException(final IllegalArgumentException exception) {
    log.error(exception.getMessage(), exception);
    return BaseResponse.fail(i18n.get(CommonErrorCode.INVALID_FORMAT.getKey()));
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(value = JsonMappingException.class)
  BaseResponse<Void> handleException(final JsonMappingException exception) {
    log.error(exception.getMessage(), exception);
    val paths = exception.getPath();
    if (CollectionUtils.isNotEmpty(paths)) {
      final String fieldName = paths.stream()
          .map(JsonMappingException.Reference::getFieldName)
          .collect(Collectors.joining("."));
      return BaseResponse.fail(i18n.get(CommonErrorCode.INVALID_FORMAT.getKey()), fieldName);
    }
    return BaseResponse.fail(i18n.get(CommonErrorCode.INVALID_FORMAT.getKey()));
  }

  ///////////////////////////////////////
  ///// SERVICE EXCHANGE EXCEPTIONS /////
  ///////////////////////////////////////

  @ResponseBody
  @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
  @ExceptionHandler(value = FeignException.class)
  BaseResponse<Void> handleException(final FeignException exception) {
    log.error(exception.getMessage(), exception);
    return BaseResponse.fail(i18n.get(CommonErrorCode.CLIENT_EXCHANGE_ERROR.getKey()));
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
  @ExceptionHandler(value = RetryableException.class)
  BaseResponse<Void> handleException(final RetryableException exception) {
    log.error(exception.getMessage(), exception);
    return BaseResponse.fail(i18n.get(CommonErrorCode.CLIENT_EXCHANGE_ERROR.getKey()));
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
  @ExceptionHandler(value = HttpServerErrorException.class)
  BaseResponse<Void> handleException(final HttpServerErrorException exception) {
    log.error(exception.getMessage(), exception);
    return BaseResponse.fail(i18n.get(CommonErrorCode.CLIENT_EXCHANGE_ERROR.getKey()));
  }

  //////////////////////////////
  ///// PROJECT EXCEPTIONS /////
  //////////////////////////////

  @ResponseBody
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(value = DomainException.class)
  BaseResponse<Void> handleException(final DomainException exception) {
    log.error(exception.getMessage(), exception.getField(), exception);
    return BaseResponse.fail(
        i18n.get(exception.getKey().getKey(), exception.getObjects()),
        exception.getField()
    );
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.OK)
  @ExceptionHandler(value = ValidationException.class)
  BaseResponse<Void> handleException(final ValidationException exception) {
    return BaseResponse.fail(i18n.get(exception.getI18nKey()), exception.getField());
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.OK)
  @ExceptionHandler(value = EphrException.class)
  BaseResponse<Void> handleException(final EphrException exception) {
    return BaseResponse.fail(i18n.get(exception.getI18nKey()), exception.getCode());
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.OK)
  @ExceptionHandler(value = FieldEphrException.class)
  BaseResponse<Void> handleException(final FieldEphrException exception) {
    String message =  i18n.get(exception.getI18nKey());
    if (exception.getMessageCustom() != null){
      message = exception.getMessageCustom();
    }
    return BaseResponse.fail(message , exception.getCode(), exception.getFields());
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.OK)
  @ExceptionHandler(value = ResourceNotFoundException.class)
  BaseResponse<Void> handleException(final ResourceNotFoundException exception) {
    log.error(exception.getMessage(), exception.getField(), exception);
    return BaseResponse.fail(
        i18n.get(exception.getKey().getKey(), exception.getObjects()),
        exception.getField()
    );
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  @ExceptionHandler(value = FieldValidationException.class)
  BaseResponse<Void> handleException(final FieldValidationException exception) {
    log.error(exception.getMessage(), exception.getField(), exception);
    val fieldViolations = exception.getFieldViolations()
        .stream()
        .map(fv -> FieldViolation.of(
                fv.getField(),
                i18n.get(fv.getKey().getKey(), fv.getObjects()),
                fv.getExtraData()
            )
        ).toList();
    return BaseResponse.fail(
        fieldViolations
    );
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  @ExceptionHandler(value = ServiceExchangeException.class)
  BaseResponse<Void> handleException(final ServiceExchangeException exception) {
    log.error(exception.getClass().getSimpleName(), exception);
    if (!exception.getMessage().isEmpty()) {
      return BaseResponse.fail(exception.getMessage());
    }
    return BaseResponse.fail(i18n.get(CommonErrorCode.CLIENT_EXCHANGE_ERROR.getKey()));
  }

  @SuppressWarnings("rawtypes")
  @ExceptionHandler(value = VasException.class)
  ResponseEntity<BaseResponse> handleException(
      final VasException exception
      , HttpServletRequest request
  ) {
    log.error(exception.getMessage(), exception);
    return handleMessageException(request, exception);
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.UNAUTHORIZED)
  @ExceptionHandler(value = PermissionDeniedException.class)
  BaseResponse<Void> handleException(final PermissionDeniedException exception) {
    log.error(exception.getMessage(), exception.getField(), exception);
    return BaseResponse.fail(
        i18n.get(exception.getKey().getKey(), exception.getField(), exception.getObjects()));
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
  @ExceptionHandler(value = FatalException.class)
  BaseResponse<Void> handleException(final FatalException exception) {
    log.error(exception.getMessage(), exception);
    return BaseResponse.fail(
        i18n.get(exception.getKey().getKey(), exception.getObjects()));
  }

  /////////////////////////////
  ///// PRIVATE FUNCTIONS /////
  /////////////////////////////

  @NotNull
  protected List<FieldViolation> getFieldViolations(final ConstraintViolationException exception) {
    return exception.getConstraintViolations()
        .stream()
        .map(v -> {
          val iterator = v.getPropertyPath().iterator();
          String propertyName = null;
          while (iterator.hasNext()) {
            propertyName = iterator.next().getName();
          }

          val params = ((ConstraintViolationImpl<?>) v).getMessageParameters()
              .entrySet()
              .stream()
              .sorted(Entry.comparingByKey())
              .map(Entry::getValue)
              .toList();

          val messageKey = v.getMessageTemplate().substring(1, v.getMessageTemplate().length() - 1);

          return FieldViolation.builder()
              .field(propertyName)
              .description(i18n.get(messageKey, params.toArray()))
              .build();
        })
        .toList();
  }

  protected boolean checkPermissionDenied(final ConstraintViolation<?> v) {
    return v.getMessageTemplate().substring(1, v.getMessageTemplate().length() - 1)
        .equalsIgnoreCase(CommonErrorCode.INVALID_PERMISSION.getKey());
  }

  @ResponseBody
  @ResponseStatus(HttpStatus.PRECONDITION_FAILED)
  @ExceptionHandler(value = PreconditionException.class)
  BaseResponse<Void> handleException(final PreconditionException exception) {
    return BaseResponse.fail(i18n.get(exception.getI18nKey()));
  }

  ///////////////////////////
  ////// VAS EXCEPTION //////
  ///////////////////////////

  @SuppressWarnings({"rawtypes", "MismatchedQueryAndUpdateOfStringBuilder"})
  protected ResponseEntity<BaseResponse> handleMessageException(
      HttpServletRequest request,
      Exception ex
  ) {
    if (ex instanceof VasException) {
      return processPopulateException(request, (VasException) ex);
    } else {
      HttpStatus status = HttpStatus.OK;
      BaseResponse errorDetails = new BaseResponse();
      log.error(ex.getLocalizedMessage(), ex);
      if (ex instanceof HttpRequestMethodNotSupportedException
          || ex instanceof MissingServletRequestParameterException) {
        status = HttpStatus.BAD_REQUEST;
        if (ex.getLocalizedMessage() != null
            && ex.getLocalizedMessage().contains(Constants.REQUIRED)) {
          errorDetails.getMetadata().setMessage(i18n.get("common.http.400"));
        } else {
          errorDetails.getMetadata().setMessage(i18n.get("common.http.400"));
        }
      } else if (ex instanceof HttpMessageConversionException
          || ex instanceof HttpMediaTypeNotSupportedException
          || ex instanceof InvalidFormatException
          || ex instanceof MethodArgumentTypeMismatchException
          || ex instanceof RequestRejectedException
          || ex instanceof MissingPathVariableException
      ) {
        status = HttpStatus.BAD_REQUEST;
        errorDetails.getMetadata().setMessage(i18n.get("common.http.400"));
      } else if (ex instanceof MethodArgumentNotValidException) {
        StringBuilder message = new StringBuilder();
        BindingResult bindingresult = ((MethodArgumentNotValidException) ex).getBindingResult();
        List<FieldError> fieldErrors = bindingresult.getFieldErrors();
        for (FieldError error : fieldErrors) {
          message.append(error.getField())
              .append(": ")
              .append(error.getDefaultMessage())
              .append(";");
        }
        errorDetails.getMetadata().setMessage(message.toString());
      } else if (ex instanceof BindException) {
        StringBuilder message = new StringBuilder();
        BindingResult bindingresult = ((BindException) ex).getBindingResult();
        List<FieldError> fieldErrors = bindingresult.getFieldErrors();
        for (FieldError error : fieldErrors) {
          message.append(error.getField())
              .append(": ")
              .append(error.getDefaultMessage())
              .append(";");
        }
        errorDetails.getMetadata().setMessage(i18n.get("common.http.400"));
      } else {
        status = HttpStatus.INTERNAL_SERVER_ERROR;
        errorDetails.getMetadata().setMessage(i18n.get("common.error"));
      }
      return new ResponseEntity<>(errorDetails, status);
    }
  }

  @SuppressWarnings("rawtypes")
  protected ResponseEntity<BaseResponse> processPopulateException(
      HttpServletRequest request,
      VasException ex
  ) {
    if (ex.getCode() == 401) {
      BaseResponse errorDetails = new BaseResponse();
      if (StringUtils.isEmpty(ex.getMessage())) {
        errorDetails.getMetadata().setMessage(i18n.get("account.token.expire"));
      } else {
        errorDetails.getMetadata().setMessage(ex.getMessage());
      }
      return new ResponseEntity<>(errorDetails, HttpStatus.UNAUTHORIZED);
    } else if (ex.getCode() >= 400) {
      BaseResponse errorDetails = new BaseResponse();
      errorDetails.getMetadata().setMessage(ex.getLocalizedMessage());
      return new ResponseEntity<>(errorDetails, HttpStatus.resolve(ex.getCode()));
    } else {
      BaseResponse errorDetails = new BaseResponse();
      errorDetails.getMetadata().setMessage(ex.getLocalizedMessage());
      return new ResponseEntity<>(errorDetails, HttpStatus.OK);
    }
  }
}
