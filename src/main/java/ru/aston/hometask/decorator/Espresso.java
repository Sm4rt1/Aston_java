package ru.aston.hometask.decorator;

public class Espresso implements Coffee {
    @Override
    public String description() {
        return "Эспрессо";
    }

    @Override
    public int price() {
        return 100;
    }
}
