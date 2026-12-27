package ru.aston.hometask.strategy;

public class Navigator {
    private TravelStrategy strategy;

    public Navigator(TravelStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(TravelStrategy strategy) {
        this.strategy = strategy;
    }

    public double travelTime(double kilometers) {
        return strategy.hours(kilometers);
    }
}
