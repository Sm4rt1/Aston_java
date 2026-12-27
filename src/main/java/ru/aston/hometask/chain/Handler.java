package ru.aston.hometask.chain;

public class Handler {
    private final String name;
    private final int maxLevel;
    private final Handler next;

    public Handler(String name, int maxLevel, Handler next) {
        this.name = name;
        this.maxLevel = maxLevel;
        this.next = next;
    }

    public String handle(int level) {
        if (level <= maxLevel) {
            return name + " обработал заявку уровня " + level;
        }
        if (next != null) {
            return next.handle(level);
        }
        return "Нет обработчика для уровня " + level;
    }
}
