package structural;

public class Proxy {
    interface Image {
        void display();
    }

    // Real, expensive-to-create object
    static class RealImage implements Image {
        private final String fileName;

        public RealImage(String fileName) {
            this.fileName = fileName;
            loadFromDisk(); // Expensive operation
        }

        private void loadFromDisk() {
            System.out.println("Loading " + fileName + " from disk...");
        }

        @Override
        public void display() {
            System.out.println("Displaying " + fileName);
        }
    }

    // Proxy controls access and delays creation until it's actually needed
    static class ProxyImage implements Image {
        private RealImage realImage;
        private final String fileName;

        public ProxyImage(String fileName) {
            this.fileName = fileName;
        }

        @Override
        public void display() {
            if (realImage == null) {
                realImage = new RealImage(fileName); // lazy initialization
            }
            realImage.display();
        }
    }


    public static void main(String[] args) {
        Image image = new ProxyImage("photo.jpg");

        System.out.println("Image object created, but not loaded yet.");
        System.out.println("Calling display() for the first time:");
        image.display(); // Loads AND displays

        System.out.println("Calling display() again:");
        image.display(); // Only displays, no reload
    }

}
