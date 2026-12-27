package ru.aston.hometask.builder;

import java.util.Objects;

public final class ComputerBuilder {
    private static final int DEFAULT_MEMORY_GB = 8;
    private static final int DEFAULT_SSD_GB = 256;

    private final String processor;
    private int memoryGb = DEFAULT_MEMORY_GB;
    private int ssdGb = DEFAULT_SSD_GB;

    public ComputerBuilder(final String processor) {
        this.processor = Objects.requireNonNull(processor, "Процессор не задан");
    }

    public ComputerBuilder memory(final int gigabytes) {
        memoryGb = gigabytes;
        return this;
    }

    public ComputerBuilder ssd(final int gigabytes) {
        ssdGb = gigabytes;
        return this;
    }

    public Computer build() {
        return new Computer(processor, memoryGb, ssdGb);
    }
}
