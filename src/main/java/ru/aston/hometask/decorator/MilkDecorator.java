package ru.aston.hometask.decorator;

public class MilkDecorator implements Coffee {
    private final Coffee coffee;

    public MilkDecorator(Coffee coffee) {
        this.coffee = coffee;
    }

    @Override
    public String description() {
        return coffee.description() + " с молоком";
    }

    @Override
    public int price() {
        return coffee.price() + 30;
    }
}
