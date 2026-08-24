package creational.builderpattern.computer;



public final class Computer {

    // Required fields
    private final String cpu;
    private final String ram;

    // Optional fields
    private final String storage;
    private final String graphicsCard;
    private final String operatingSystem;

    // Private constructor
    private Computer(Builder builder) {

       validate(builder);
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.graphicsCard = builder.graphicsCard;
        this.operatingSystem = builder.operatingSystem;
    }


    private static void validate(Builder builder) {

        if (builder.cpu == null || builder.cpu.isBlank()) {
            throw new IllegalArgumentException("CPU is required");
        }

        if (builder.ram == null || builder.ram.isBlank()) {
            throw new IllegalArgumentException("RAM is required");
        }
    }

    public static class Builder {

        // Required fields
        private final String cpu;
        private final String ram;

        // Optional fields
        private String storage;
        private String graphicsCard;
        private String operatingSystem;

        // Constructor for required fields
        public Builder(String cpu, String ram) {
            this.cpu = cpu;
            this.ram = ram;
        }

        // Optional field methods
        public Builder storage(String storage) {
            this.storage = storage;
            return this;
        }

        public Builder graphicsCard(String graphicsCard) {
            this.graphicsCard = graphicsCard;
            return this;
        }

        public Builder operatingSystem(String operatingSystem) {
            this.operatingSystem = operatingSystem;
            return this;
        }

        // Creates the final immutable object
        public Computer build() {
            return new Computer(this);
        }
    }

    // Getters
    public String getCpu() {
        return cpu;
    }

    public String getRam() {
        return ram;
    }

    public String getStorage() {
        return storage;
    }

    public String getGraphicsCard() {
        return graphicsCard;
    }

    public String getOperatingSystem() {
        return operatingSystem;
    }
}