package ru.aston.hometask.builder;

public final class Computer {
    private final String processor;
    private final int memory;
    private final int ssd;

    private Computer(Builder builder) {
        processor = builder.processor;
        memory = builder.memory;
        ssd = builder.ssd;
    }

    @Override
    public String toString() {
        return processor + ", ОЗУ " + memory + " ГБ, SSD " + ssd + " ГБ";
    }

    public static class Builder {
        private final String processor;
        private int memory = 8;
        private int ssd = 256;

        public Builder(String processor) {
            this.processor = processor;
        }

        public Builder memory(int gigabytes) {
            memory = gigabytes;
            return this;
        }

        public Builder ssd(int gigabytes) {
            ssd = gigabytes;
            return this;
        }

        public Computer build() {
            if (processor == null || processor.isBlank() || memory <= 0 || ssd <= 0) {
                throw new IllegalArgumentException("Проверьте конфигурацию компьютера");
            }
            return new Computer(this);
        }
    }
}
