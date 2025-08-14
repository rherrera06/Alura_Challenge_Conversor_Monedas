package com.conversor.model;

public class ConversionResponse {
    private final String result;
    private final String base_code;
    private final String target_code;
    private final double conversion_rate;
    private final double conversion_result;

    public ConversionResponse(String result, String base_code, String target_code, double conversion_rate, double conversion_result) {
        this.result = result;
        this.base_code = base_code;
        this.target_code = target_code;
        this.conversion_rate = conversion_rate;
        this.conversion_result = conversion_result;
    }

    public String result() {
        return result;
    }

    public String base_code() {
        return base_code;
    }

    public String target_code() {
        return target_code;
    }

    public double conversion_rate() {
        return conversion_rate;
    }

    public double conversion_result() {
        return conversion_result;
    }
}