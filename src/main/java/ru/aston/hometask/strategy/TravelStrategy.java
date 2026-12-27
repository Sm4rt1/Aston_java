package ru.aston.hometask.strategy;

@FunctionalInterface
public interface TravelStrategy {
    double hours(final double kilometers);
}
