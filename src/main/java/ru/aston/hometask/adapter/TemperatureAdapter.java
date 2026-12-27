package ru.aston.hometask.adapter;

public class TemperatureAdapter implements TemperatureSensor {
    private final FahrenheitSensor sensor;

    public TemperatureAdapter(FahrenheitSensor sensor) {
        this.sensor = sensor;
    }

    @Override
    public double celsius() {
        return (sensor.readFahrenheit() - 32) * 5 / 9;
    }
}
