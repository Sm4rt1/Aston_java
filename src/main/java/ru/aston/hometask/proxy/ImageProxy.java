package ru.aston.hometask.proxy;

public class ImageProxy implements Image {
    private final String filename;
    private Image image;

    public ImageProxy(String filename) {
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
