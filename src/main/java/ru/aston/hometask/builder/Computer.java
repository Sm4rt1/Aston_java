package ru.aston.hometask.builder;

import java.util.Objects;

public record Computer(String processor, int memoryGb, int ssdGb) {
    public Computer {
        if (Objects.requireNonNull(processor, "Процессор не задан").isBlank()) {
            throw new IllegalArgumentException("Название процессора не должно быть пустым");
        }
        if (memoryGb <= 0 || ssdGb <= 0) {
            throw new IllegalArgumentException("Объёмы ОЗУ и SSD должны быть положительными");
        }
    }

    @Override
    public String toString() {
        return processor + ", ОЗУ " + memoryGb + " ГБ, SSD " + ssdGb + " ГБ";
    }
}
