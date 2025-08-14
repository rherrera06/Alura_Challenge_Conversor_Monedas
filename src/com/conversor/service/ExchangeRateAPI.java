package com.conversor.service;

import com.conversor.config.ConfigLoader;
import com.conversor.model.ConversionResponse;
import com.google.gson.Gson;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExchangeRateAPI {
    private final String apiKey;
    private final String apiUrl;
    private final HttpClient client;
    private final Gson gson;

    public ExchangeRateAPI(ConfigLoader config) {
        this.apiKey = config.getProperty("api.key");
        this.apiUrl = config.getProperty("api.url");
        this.client = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public ConversionResponse getConversion(String baseCode, String targetCode) {
        String address = String.format("%s%s/pair/%s/%s", apiUrl, apiKey, baseCode, targetCode);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(address))
                .build();
        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            return gson.fromJson(response.body(), ConversionResponse.class);
        } catch (Exception e) {
            System.err.println("Error al contactar la API: " + e.getMessage());
            return null;
        }
    }
}