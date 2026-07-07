package com.lao.core.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.lao.core.enums.CommonErrorCode;
import com.lao.core.exception.app.FatalException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class JsonUtils {

  private final ObjectMapper objectMapper;

  public <T> T fromJson(final TypeReference<T> type, final String jsonPacket) {
    try {
      return objectMapper.readValue(jsonPacket.replace("\\\"", "\""), type);
    } catch (Exception e) {
      log.error(e.getMessage(), e);
      throw new FatalException(CommonErrorCode.SOMETHING_WENT_WRONG);
    }
  }

  public <T> T fromJson(String jsonString, Class<T> clazz) {
    try {
      return objectMapper.readValue(jsonString, clazz);
    } catch (Exception e) {
      throw new RuntimeException("Error converting JSON string to Object", e);
    }
  }

  public String toJson(final Object object) throws JsonProcessingException {
    return objectMapper.writer().withDefaultPrettyPrinter().writeValueAsString(object);
  }

  public <T> T fromObject(Object object, TypeReference<T> type) {
    return objectMapper.convertValue(object, type);
  }

  public ObjectNode createObjectNode() {
    return objectMapper.createObjectNode();
  }

  public JsonNode toJsonNode(String json) throws JsonProcessingException {
    return objectMapper.readTree(json);
  }
  public ArrayNode createArrayNode() {
    return objectMapper.createArrayNode();
  }
}
