package ru.aston.hometask.decorator;

import java.util.Objects;

public class MilkDecorator implements Coffee {
    private static final int MILK_PRICE_RUB = 30;

    private final Coffee coffee;

    public MilkDecorator(final Coffee coffee) {
        this.coffee = Objects.requireNonNull(coffee, "Напиток отсутствует");
    }

    @Override
    public String description() {
        return coffee.description() + " с молоком";
    }

    @Override
    public int price() {
        return coffee.price() + MILK_PRICE_RUB;
    }
}
