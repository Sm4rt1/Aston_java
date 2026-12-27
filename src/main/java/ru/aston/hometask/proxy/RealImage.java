package ru.aston.hometask.proxy;

import java.util.Objects;

class RealImage implements Image {
    private final String filename;

    RealImage(final String filename) {
        if (Objects.requireNonNull(filename, "Имя файла не задано").isBlank()) {
            throw new IllegalArgumentException("Имя файла не должно быть пустым");
        }
        this.filename = filename;
        System.out.println("Загрузка изображения " + filename);
    }

    @Override
    public void display() {
        System.out.println("Показ изображения " + filename);
    }
}
