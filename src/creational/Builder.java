package creational;

public class Builder {
    public static class Computer {
        // Required
        private final String cpu;
        private final String ram;
        // Optional
        private final String storage;
        private final boolean hasGraphicsCard;
        private final boolean hasWifi;

        private Computer(builder builder) {
            this.cpu = builder.cpu;
            this.ram = builder.ram;
            this.storage = builder.storage;
            this.hasGraphicsCard = builder.hasGraphicsCard;
            this.hasWifi = builder.hasWifi;
        }

        @Override
        public String toString() {
            return "Computer [CPU=" + cpu + ", RAM=" + ram + ", Storage=" + storage
                    + ", GraphicsCard=" + hasGraphicsCard + ", WiFi=" + hasWifi + "]";
        }

        public static class builder {

            private final String cpu;
            private final String ram;
            private String storage = "256GB SSD"; // default
            private boolean hasGraphicsCard = false;
            private boolean hasWifi = true;

            public builder(String cpu, String ram) {
                this.cpu = cpu;
                this.ram = ram;
            }

            public builder storage(String storage) {
                this.storage = storage;
                return this;
            }

            public builder graphicsCard(boolean value) {
                this.hasGraphicsCard = value;
                return this;
            }

            public builder wifi(boolean value) {
                this.hasWifi = value;
                return this;
            }

            public Computer build() {
                return new Computer(this);
            }
        }

        public static void main(String[] args) {
            Computer gamingPC = new Computer.builder("Intel i9", "32GB")
                    .storage("1TB SSD")
                    .graphicsCard(true)
                    .build();

            Computer officePC = new Computer.builder("Intel i5", "8GB")
                    .wifi(false)
                    .build();

            System.out.println(gamingPC);
            System.out.println(officePC);
        }
    }
}
