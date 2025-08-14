package com.conversor.ui;

import com.conversor.model.ConversionResponse;
import com.conversor.model.Currency;
import com.conversor.service.CurrencyConverterService;
import java.util.Scanner;

public class UserInterface {
    private final CurrencyConverterService converterService;
    private final Scanner scanner;

    public UserInterface(CurrencyConverterService converterService) {
        this.converterService = converterService;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int option;
        do {
            showMenu();
            option = readOption();
            handleOption(option);
        } while (option != 0);
        System.out.println("¡Gracias por usar el conversor! Nos Vemos.");
        scanner.close();
    }

    private void showMenu() {
        System.out.println("\n==================================================");
        System.out.println("      Hola, Bienvenido al Conversor de Monedas      ");
        System.out.println("==================================================");
        System.out.println(" 1. Realizar una conversión");
        System.out.println(" 2. Mostrar listado de monedas disponibles");
        System.out.println(" 0. Salir");
        System.out.println("==================================================");
        System.out.print("Seleccione una opción: ");
    }

    private int readOption() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void handleOption(int option) {
        switch (option) {
            case 1 -> performConversion();
            case 2 -> showCurrencies();
            case 0 -> {}
            default -> System.out.println("Opción inválida, por favor intente de nuevo.");
        }
    }

    private void showCurrencies() {
        System.out.println("\n--- Listado de Monedas Disponibles ---");
        System.out.printf("%-10s | %-40s | %-30s%n", "Código", "País", "Moneda");
        System.out.println("---------------------------------------------------------------------------------");
        for (Currency currency : converterService.getCurrencies()) {
            System.out.printf("%-10s | %-40s | %-30s%n", currency.code(), currency.country(), currency.name());
        }
    }

    private void performConversion() {
        System.out.print("Ingrese el código de la moneda de origen (ej. USD): ");
        String from = scanner.nextLine().toUpperCase();

        System.out.print("Ingrese el código de la moneda de destino (ej. CLP): ");
        String to = scanner.nextLine().toUpperCase();

        System.out.print("Ingrese el monto a convertir: ");
        double amount;
        try {
            amount = Double.parseDouble(scanner.nextLine());
            if (amount <= 0) {
                System.out.println("El monto debe ser un número positivo.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Monto inválido. Por favor ingrese un número.");
            return;
        }

        ConversionResponse result = converterService.convert(from, to, amount);

        if (result != null && result.result().equalsIgnoreCase("success")) {
            System.out.println("\n--- Resultado ---");
            System.out.printf("Tasa de cambio: 1 %s = %.4f %s%n", from, result.conversion_rate(), to);
            System.out.printf("Resultado: %.2f %s son %.2f %s%n", amount, from, result.conversion_result(), to);
            System.out.println("-----------------");
        } else {
            System.out.println("\nNo se pudo realizar la conversión. Verifique los códigos de moneda.");
        }
    }
}