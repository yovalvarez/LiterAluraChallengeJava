package com.literAluraChallengeJava.literAluraChallengeJava.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsumoAPI {
    
    // Metodo para obtener datos de una URL
    public String obtenerDatos(String url) {
        // Crear el cliente HTTP
        HttpClient client = HttpClient.newHttpClient();
        
        // Construir la peticion
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();
        
        HttpResponse<String> response = null;
        
        try {
            // Enviar la peticion y obtener la respuesta
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Error al consumir la API: " + e.getMessage());
        }
        
        // Retornar el cuerpo de la respuesta en formato JSON
        return response.body();
    }
}

