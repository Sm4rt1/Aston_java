package ru.aston.hometask.chain;

import java.util.Objects;

public class Handler {
    private final String name;
    private final int maxLevel;
    private final Handler next;

    public Handler(final String name, final int maxLevel, final Handler next) {
        if (Objects.requireNonNull(name, "Имя обработчика не задано").isBlank()) {
            throw new IllegalArgumentException("Имя обработчика не должно быть пустым");
        }
        this.name = name;
        if (maxLevel < 1) {
            throw new IllegalArgumentException("Максимальный уровень должен быть положительным");
        }
        this.maxLevel = maxLevel;
        this.next = next;
    }

    public String handle(final int level) {
        if (level < 1) {
            throw new IllegalArgumentException("Уровень заявки должен быть положительным");
        }
        if (level <= maxLevel) {
            return name + " обработал заявку уровня " + level;
        }
        if (next != null) {
            return next.handle(level);
        }
        return "Нет обработчика для уровня " + level;
    }
}
