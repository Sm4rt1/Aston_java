package ru.aston.hometask.proxy;

class RealImage implements Image {
    private final String filename;

    RealImage(String filename) {
        this.filename = filename;
        System.out.println("Загрузка изображения " + filename);
    }

    @Override
    public void display() {
        System.out.println("Показ изображения " + filename);
    }
}
