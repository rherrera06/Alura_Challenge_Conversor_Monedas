package com.conversor.model;

import com.google.gson.annotations.SerializedName;

public record Currency(
        @SerializedName("Codigo") String code,
        @SerializedName("Nombre_Moneda") String name,
        @SerializedName("Pais") String country
) {}