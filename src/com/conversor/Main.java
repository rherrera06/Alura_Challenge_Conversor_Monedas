package com.conversor;


import com.conversor.config.ConfigLoader;
import com.conversor.service.CurrencyConverterService;
import com.conversor.service.ExchangeRateAPI;
import com.conversor.ui.UserInterface;

public class Main {
    public static void main(String[] args) {
        // 1. Carga la configuración (API Key, etc.)
        ConfigLoader config = new ConfigLoader();

        // 2. Prepara el cliente de la API con esa configuración
        ExchangeRateAPI api = new ExchangeRateAPI(config);

        // 3. Prepara el servicio de conversión que usa la API
        CurrencyConverterService converterService = new CurrencyConverterService(api);

        // 4. Prepara la interfaz de usuario, que usa el servicio de conversión
        UserInterface ui = new UserInterface(converterService);

        // 5. Inicia la aplicación
        ui.start();
    }
}