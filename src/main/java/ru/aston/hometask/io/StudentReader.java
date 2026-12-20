package ru.aston.hometask.io;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.aston.hometask.model.Student;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class StudentReader {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private StudentReader() {
    }

    public static List<Student> read(Path path) throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            return MAPPER.readValue(reader, new TypeReference<List<Student>>() {});
        }
    }
}
