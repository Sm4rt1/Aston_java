package ru.aston.hometask.model;

public record Book(String title, int pages, int publicationYear) {
    public Book {
        if (title.isBlank() || pages <= 0 || publicationYear <= 0) {
            throw new IllegalArgumentException("Некорректные данные книги: " + title);
        }
    }
}
