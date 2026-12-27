package ru.aston.hometask.proxy;

import java.util.Objects;

public class ImageProxy implements Image {
    private final String filename;
    private Image image;

    public ImageProxy(final String filename) {
        if (Objects.requireNonNull(filename, "Имя файла не задано").isBlank()) {
            throw new IllegalArgumentException("Имя файла не должно быть пустым");
        }
        this.filename = filename;
    }

    @Override
    public void display() {
        if (image == null) {
            image = new RealImage(filename);
        }
        image.display();
    }
}
