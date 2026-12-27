package ru.aston.hometask.strategy;

import java.util.Objects;

public class Navigator {
    private TravelStrategy strategy;

    public Navigator(final TravelStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy, "Стратегия передвижения отсутствует");
    }

    public void setStrategy(final TravelStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy, "Стратегия передвижения отсутствует");
    }

    public double travelTime(final double kilometers) {
        if (!Double.isFinite(kilometers) || kilometers < 0) {
            throw new IllegalArgumentException("Расстояние должно быть конечным и неотрицательным");
        }
        return strategy.hours(kilometers);
    }
}
