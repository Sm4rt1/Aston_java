package ru.aston.hometask;

import ru.aston.hometask.strategy.Navigator;
import ru.aston.hometask.chain.Handler;
import ru.aston.hometask.builder.Computer;
import ru.aston.hometask.proxy.ImageProxy;
import ru.aston.hometask.decorator.Coffee;
import ru.aston.hometask.decorator.Espresso;
import ru.aston.hometask.decorator.MilkDecorator;
import ru.aston.hometask.adapter.TemperatureSensor;
import ru.aston.hometask.adapter.FahrenheitSensor;
import ru.aston.hometask.adapter.TemperatureAdapter;

public class Main {
    public static void main(String[] args) {
        System.out.println("1. Стратегия");
        Navigator navigator = new Navigator(distance -> distance / 5.0);
        System.out.println("Пешком 20 км: " + navigator.travelTime(20) + " ч");
        navigator.setStrategy(distance -> distance / 20.0);
        System.out.println("На велосипеде 20 км: " + navigator.travelTime(20) + " ч");

        System.out.println("\n2. Цепочка обязанностей");
        Handler chain = new Handler("Специалист", 1, new Handler("Инженер", 2, null));
        System.out.println(chain.handle(1));
        System.out.println(chain.handle(2));
        System.out.println(chain.handle(3));

        System.out.println("\n3. Билдер");
        Computer computer = new Computer.Builder("Ryzen 5")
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
