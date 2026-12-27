package ru.aston.hometask;

import ru.aston.hometask.adapter.FahrenheitSensor;
import ru.aston.hometask.adapter.TemperatureAdapter;
import ru.aston.hometask.adapter.TemperatureSensor;
import ru.aston.hometask.builder.Computer;
import ru.aston.hometask.builder.ComputerBuilder;
import ru.aston.hometask.chain.Handler;
import ru.aston.hometask.decorator.Coffee;
import ru.aston.hometask.decorator.Espresso;
import ru.aston.hometask.decorator.MilkDecorator;
import ru.aston.hometask.proxy.ImageProxy;
import ru.aston.hometask.strategy.Navigator;

public class Main {
    private static final int DISTANCE_KM = 20;
    private static final double WALKING_SPEED_KMH = 5.0;
    private static final double CYCLING_SPEED_KMH = 20.0;
    private static final int SPECIALIST_LEVEL = 1;
    private static final int ENGINEER_LEVEL = 2;
    private static final int UNSUPPORTED_LEVEL = 3;

    public static void main(final String[] args) {
        System.out.println("1. Стратегия");
        Navigator navigator = new Navigator(distance -> distance / WALKING_SPEED_KMH);
        System.out.println("Пешком " + DISTANCE_KM + " км: " + navigator.travelTime(DISTANCE_KM) + " ч");
        navigator.setStrategy(distance -> distance / CYCLING_SPEED_KMH);
        System.out.println("На велосипеде " + DISTANCE_KM + " км: " + navigator.travelTime(DISTANCE_KM) + " ч");

        System.out.println("\n2. Цепочка обязанностей");
        Handler chain = new Handler("Специалист", SPECIALIST_LEVEL,
                new Handler("Инженер", ENGINEER_LEVEL, null));
        System.out.println(chain.handle(SPECIALIST_LEVEL));
        System.out.println(chain.handle(ENGINEER_LEVEL));
        System.out.println(chain.handle(UNSUPPORTED_LEVEL));

        System.out.println("\n3. Билдер");
        Computer computer = new ComputerBuilder("Ryzen 5")
                .memory(16)
                .ssd(512)
                .build();
        System.out.println(computer);

        System.out.println("\n4. Прокси");
        ImageProxy image = new ImageProxy("photo.png");
        image.display();
        image.display();

        System.out.println("\n5. Декоратор");
        Coffee coffee = new Espresso();
        System.out.println(coffee.description() + " — " + coffee.price() + " руб.");
        coffee = new MilkDecorator(coffee);
        System.out.println(coffee.description() + " — " + coffee.price() + " руб.");

        System.out.println("\n6. Адаптер");
        TemperatureSensor sensor = new TemperatureAdapter(new FahrenheitSensor());
        System.out.println("Температура: " + sensor.celsius() + " °C");
    }
}
