package ru.aston.hometask.decorator;

public class Espresso implements Coffee {
    private static final int PRICE_RUB = 100;

    @Override
    public String description() {
        return "Эспрессо";
    }

    @Override
    public int price() {
        return PRICE_RUB;
    }
}
