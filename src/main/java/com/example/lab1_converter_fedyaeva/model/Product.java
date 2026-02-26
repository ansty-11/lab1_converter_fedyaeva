package com.example.lab1_converter_fedyaeva.model;

public enum Product {

    Мука("Мука", 130.0, 160.0),
    Гречка("Гречка", 210.0, 165.0),
    Какао_порошок("Какао-порошок", 120.0, 95.0),
    Крахмал("Крахмал", 160.0, 130.0),
    Рис("Рис", 230.0, 180.0),
    Макароны("Макароны", 200.0, 160.0),
    Сахарная_пудра("Сахарная пудра", 180.0, 140.0),
    Сода("Сода", 290.0, 230.0);

    private final String name;
    /** Грамм в гранёном стакане (250 мл) */
    private final double gramsPerCup250;
    /** Грамм в чайном стакане (200 мл) */
    private final double gramsPerCup200;

    Product(String name, double gramsPerCup250, double gramsPerCup200) {
        this.name = name;
        this.gramsPerCup250 = gramsPerCup250;
        this.gramsPerCup200 = gramsPerCup200;
    }

    public String getName() { return name; }
    public double getGramsPerCup250() { return gramsPerCup250; }
    public double getGramsPerCup200() { return gramsPerCup200; }
}
