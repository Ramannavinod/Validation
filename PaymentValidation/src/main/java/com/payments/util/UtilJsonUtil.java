package com.payments.util;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class UtilJsonUtil {

    private final ObjectMapper objectMapper = new ObjectMapper();
   
    public <T> T convertJsonToObject(String jsonString, Class<T> clazz) {
        if (jsonString == null || jsonString.trim().isEmpty() || clazz == null) {
            return null;
        }
        try {
            return objectMapper.readValue(jsonString, clazz);
        } catch (Exception e) {
            // log exception and return null per requirements
            log.error("Failed to convert JSON to {}: {}", clazz != null ? clazz.getSimpleName() : "unknown", e.getMessage(), e);
            return null;
        }
    }

    public String convertObjectToJson(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            // log exception and return null per requirements
            log.error("Failed to convert object to JSON for class {}: {}", obj.getClass().getSimpleName(), e.getMessage(), e);
            return null;
        }
    }
}