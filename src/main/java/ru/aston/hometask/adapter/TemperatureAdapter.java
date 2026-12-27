package ru.aston.hometask.adapter;

import java.util.Objects;

public class TemperatureAdapter implements TemperatureSensor {
    private static final double FREEZING_POINT_F = 32.0;
    private static final double FAHRENHEIT_DEGREES_PER_CELSIUS = 1.8;

    private final FahrenheitSensor sensor;

    public TemperatureAdapter(final FahrenheitSensor sensor) {
        this.sensor = Objects.requireNonNull(sensor, "Датчик отсутствует");
    }

    @Override
    public double celsius() {
        return (sensor.readFahrenheit() - FREEZING_POINT_F) / FAHRENHEIT_DEGREES_PER_CELSIUS;
    }
}
