package com.conversor.service;

import com.conversor.model.ConversionResponse;
import com.conversor.model.Currency;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

public class CurrencyConverterService {
    private final ExchangeRateAPI exchangeRateAPI;
    private List<Currency> currencies;

    public CurrencyConverterService(ExchangeRateAPI exchangeRateAPI) {
        this.exchangeRateAPI = exchangeRateAPI;
        loadCurrencies();
    }

    private void loadCurrencies() {
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("Listado.json")) {
            if (is == null) {
                System.err.println("Error: No se pudo encontrar Listado.json");
                currencies = Collections.emptyList();
                return;
            }
            InputStreamReader reader = new InputStreamReader(is);
            Type listType = new TypeToken<List<Currency>>() {}.getType();
            currencies = new Gson().fromJson(reader, listType);
        } catch (Exception e) {
            System.err.println("Error al leer el listado de monedas: " + e.getMessage());
            currencies = Collections.emptyList();
        }
    }

    public List<Currency> getCurrencies() {
        return currencies;
    }

    public ConversionResponse convert(String from, String to, double amount) {
        ConversionResponse response = exchangeRateAPI.getConversion(from, to);

        if (response != null && response.result().equalsIgnoreCase("success")) {
            double conversionResult = amount * response.conversion_rate();
            return new ConversionResponse(
                    response.result(),
                    response.base_code(),
                    response.target_code(),
                    response.conversion_rate(),
                    conversionResult
            );
        }
        return response;
    }
}