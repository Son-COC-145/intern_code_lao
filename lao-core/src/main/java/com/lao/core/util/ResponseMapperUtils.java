package com.lao.core.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import lombok.RequiredArgsConstructor;
import lombok.val;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;

@Component
@RequiredArgsConstructor
public class ResponseMapperUtils {
    private static final Logger log = LoggerFactory.getLogger(ResponseMapperUtils.class);
    private final JsonUtils jsonUtils;

    public boolean isRequestSuccess(String jsonResponse, String mappingCode) throws JsonProcessingException {
        if(Objects.isNull(mappingCode) || mappingCode.isEmpty()) {return true;}
        Map<String,String> mapping = getHisMapping(mappingCode);
        log.info("********************** check request ******************");
        log.info(mapping.toString());
        String successCode = Objects.nonNull(mapping.get("value")) ? String.valueOf(mapping.get("value")).trim() : "-1";
        String[] statusData = successCode.split(",");
        JsonNode jsonNode = jsonUtils.toJsonNode(jsonResponse);
        if(Objects.nonNull(mapping.get("status"))) {
            val code = jsonNode.get(mapping.get("status"));
            String status =  String.valueOf(code).replaceAll("\"", "");
            log.info("request status: {}",status);
            for(String responseCode : statusData) {
                log.info("***** check status: {}",responseCode);
                if(responseCode.equals(status)) {
                    return true;
                }
            }
        }
        log.info("request failed");
        return false;
    }

    public boolean isUnAuthorize(String jsonResponse, String mappingCode) throws JsonProcessingException {
        if(Objects.isNull(mappingCode) || mappingCode.isEmpty()) {return false;}
        return isRequestSuccess(jsonResponse,mappingCode);
    }

    public Map<String, String> getHisMapping(String mappingJson) {
        TypeReference<Map<String, String>> typeRef = new TypeReference<Map<String, String>>() {};
        return jsonUtils.fromJson(typeRef, mappingJson);
    }

    public JsonNode createMappedResponse(String jsonResponse, String mappingJson ) throws JsonProcessingException {
        Map<String, String> mapping = getHisMapping(mappingJson.trim());
        log.info("*********** mapping ne" + mapping);
        JsonNode rootNode = jsonUtils.toJsonNode(jsonResponse);
        log.info("*********** rootNode" + rootNode);
        if(rootNode.isArray()) {
            return mapArrayNode(mapping, (ArrayNode) rootNode);
        } else if(rootNode.isObject()) {
            String pathRoot = mapping.get("pathRoot");
            if(Objects.nonNull(pathRoot)) {
                mapping.remove("pathRoot");
                JsonNode dataNode = rootNode.path(pathRoot);
                if (dataNode.isArray()) {
                    return mapArrayNode(mapping, (ArrayNode) dataNode);
                } else {
                    return mapNode(mapping, dataNode);
                }
            } else {
                return mapNode(mapping, rootNode);
            }
        } else {
            throw new IllegalArgumentException("Invalid JSON response format");
        }
    }

    public JsonNode createResultMappedResponse(String jsonResponse,
                                               String keyTestResult,
                                               String keyImageResult,
                                               String keyMedical,
                                               String baseMapping,
                                               String testResultMapping,
                                               String imageResultMapping,
                                               String medicalMapping) throws JsonProcessingException {
        Map<String, String> mappingBasic = getHisMapping(baseMapping.trim());
        Map<String, String> mappingTestResult = getHisMapping(testResultMapping.trim());
        Map<String, String> mappingImageResult = getHisMapping(imageResultMapping.trim());
        Map<String, String> mappingMedical = getHisMapping(medicalMapping.trim());
        JsonNode rootNodeBase = jsonUtils.toJsonNode(jsonResponse);
        ArrayNode rootNodeTestResult = (ArrayNode) rootNodeBase.path(mappingBasic.get(keyTestResult));
        ArrayNode rootNodeImageResult = (ArrayNode) rootNodeBase.path(mappingBasic.get(keyImageResult));
        ArrayNode rootNodeMedical = (ArrayNode) rootNodeBase.path(mappingBasic.get(keyMedical));

        mappingBasic.remove(keyTestResult);
        mappingBasic.remove(keyImageResult);
        mappingBasic.remove(keyMedical);
        // Map the base fields
        ObjectNode mappedResponse = mapNode(mappingBasic, rootNodeBase);
        // Map the test results array
        ArrayNode mappedTestResults = mapArrayNode(mappingTestResult, rootNodeTestResult);
        mappedResponse.set(keyTestResult, mappedTestResults);

        // Map the image results array
        ArrayNode mappedImageResults = mapArrayNode(mappingImageResult, rootNodeImageResult);
        mappedResponse.set(keyImageResult, mappedImageResults);

        // Map the medical data array
        ArrayNode mappedMedicalResults = mapArrayNode(mappingMedical, rootNodeMedical);
        mappedResponse.set(keyMedical, mappedMedicalResults);

        // Return the final mapped response
        return mappedResponse;
    }

    private ArrayNode mapArrayNode(Map<String, String> mapping, ArrayNode arrayNode) {
        ArrayNode mappedArrayNode = jsonUtils.createArrayNode();
        for (JsonNode elementNode : arrayNode) {
            ObjectNode mappedNode = mapNode(mapping, elementNode);
            mappedArrayNode.add(mappedNode);
        }
        return mappedArrayNode;
    }

    private ObjectNode mapNode(Map<String, String> mapping, JsonNode elementNode) {
        ObjectNode mappedNode = jsonUtils.createObjectNode();
        for (Map.Entry<String, String> entry : mapping.entrySet()) {
            String[] pathElements = entry.getValue().trim().split("\\.");
            JsonNode currentNode = elementNode;
            for (String pathElement : pathElements) {
                currentNode = currentNode.path(pathElement.trim());
                if (currentNode.isMissingNode()) {
                    log.info("Invalid path element: " + pathElement + " in mapping: " + entry.getValue());
//                    throw new IllegalArgumentException("Invalid path element: " + pathElement + " in mapping: " + entry.getValue());
                }
            }
            mappedNode.set(entry.getKey(), currentNode);
        }
        return mappedNode;
    }

    public String createPayload(String currentPayload,String key,String value) throws JsonProcessingException {
        JsonNode jsonNode = jsonUtils.toJsonNode(currentPayload);
        if (jsonNode.isObject()) {
            ObjectNode objectNode = (ObjectNode) jsonNode;
            objectNode.put(key, value);
        }
        return jsonUtils.toJson(jsonNode);
    }
}
