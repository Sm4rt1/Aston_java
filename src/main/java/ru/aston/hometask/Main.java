package ru.aston.hometask;

import ru.aston.hometask.io.StudentReader;
import ru.aston.hometask.model.Book;
import ru.aston.hometask.model.Student;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        StudentReader.read(Path.of(args.length == 0 ? "src/main/resources/students.json" : args[0]))
                .stream()
                .peek(System.out::println)
                .map(Student::getBooks)
                .flatMap(List::stream)
                .sorted(Comparator.comparingInt(Book::pages))
                .distinct()
                .filter(book -> book.publicationYear() > 2000)
                .limit(3)
                .map(Book::publicationYear)
                .findFirst()
                .ifPresentOrElse(
                        year -> System.out.println("Год выпуска найденной книги: " + year),
                        () -> System.out.println("Подходящая книга отсутствует")
                );
    }
}
