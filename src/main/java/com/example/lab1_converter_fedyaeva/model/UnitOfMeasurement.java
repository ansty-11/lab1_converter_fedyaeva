package com.example.lab1_converter_fedyaeva.model;

public enum UnitOfMeasurement {

    GRAMM("Грамм"),
    KILOGRAMM("Килограмм"),
    CUP_250("Стаканы гранёный"),
    CUP_200("Стакан чайный");

    private String name;

    UnitOfMeasurement(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
