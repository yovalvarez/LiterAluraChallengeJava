package com.literAluraChallengeJava.literAluraChallengeJava.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ConvertirDatos {
    
    private ObjectMapper objectMapper = new ObjectMapper();
    
    // Método para convertir JSON a un objeto de una clase específica
    public <T> T convertirDatos(String json, Class<T> clase) {
        try {
            return objectMapper.readValue(json, clase);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error al convertir JSON: " + e.getMessage());
        }
    }
}

