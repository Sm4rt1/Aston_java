package ru.aston.hometask.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public final class Student {
    private static final int MIN_BOOKS = 5;

    private final String name;
    private final List<Book> books;

    @JsonCreator
    public Student(@JsonProperty("name") String name, @JsonProperty("books") List<Book> books) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("Имя студента не может быть пустым");
        }
        if (books.size() < MIN_BOOKS) {
            throw new IllegalArgumentException(name + ": требуется минимум " + MIN_BOOKS + " книг");
        }
        this.name = name;
        this.books = List.copyOf(books);
    }

    public String getName() {
        return name;
    }

    public List<Book> getBooks() {
        return books;
    }

    @Override
    public String toString() {
        return "Студент: " + name + ", количество книг: " + books.size();
    }
}
