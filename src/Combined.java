import java.util.ArrayList;
import java.util.List;

public class Combined {

    // ---------- 1. SINGLETON: shared logger/config ----------
    static class Logger {
        private static final Logger instance = new Logger();
        private Logger() {}
        public static Logger getInstance() { return instance; }
        public void log(String msg) { System.out.println("[LOG] " + msg); }
    }

    // ---------- 2. FACTORY: builds domain objects ----------
    interface Product {
        String getName();
        double getPrice();
    }

    static class Laptop implements Product {
        public String getName() { return "Laptop"; }
        public double getPrice() { return 1200.0; }
    }

    static class Mouse implements Product {
        public String getName() { return "Mouse"; }
        public double getPrice() { return 25.0; }
    }

    static class ProductFactory {
        public static Product create(String type) {
            return switch (type) {
                case "laptop" -> new Laptop();
                case "mouse" -> new Mouse();
                default -> throw new IllegalArgumentException("Unknown product: " + type);
            };
        }
    }

    // ---------- 3. BUILDER: builds domain objects step by step ----------
    static class Order {
        private final List<Product> items;
        private final String shippingAddress;

        private Order(Builder builder) {
            this.items = builder.items;
            this.shippingAddress = builder.shippingAddress;
        }

        public double total() {
            return items.stream().mapToDouble(Product::getPrice).sum();
        }

        @Override
        public String toString() {
            return "Order[items=" + items.size() + ", total=$" + total() + ", shipTo=" + shippingAddress + "]";
        }

        static class Builder {
            private final List<Product> items = new ArrayList<>();
            private String shippingAddress = "Not specified";

            public Builder addItem(Product product) {
                items.add(product);
                return this;
            }

            public Builder shipTo(String address) {
                this.shippingAddress = address;
                return this;
            }

            public Order build() {
                return new Order(this);
            }
        }
    }

    // ---------- 4. ADAPTER: integrates an external/legacy library ----------
    static class ExternalPaymentGateway {
        public void makePayment(double amountInCents) {
            System.out.println("External gateway charged " + amountInCents + " cents");
        }
    }

    interface PaymentProcessor {
        void pay(double amountInDollars);
    }

    static class PaymentAdapter implements PaymentProcessor {
        private final ExternalPaymentGateway gateway = new ExternalPaymentGateway();

        public void pay(double amountInDollars) {
            gateway.makePayment(amountInDollars * 100); // dollars -> cents
        }
    }

    // ---------- 5. FACADE: hides Factory + Builder + Adapter behind one call ----------
    static class OrderFacade {
        private final PaymentProcessor paymentProcessor = new PaymentAdapter();
        private final Logger logger = Logger.getInstance();

        public void placeOrder(String address) {
            Product laptop = ProductFactory.create("laptop");
            Product mouse = ProductFactory.create("mouse");

            Order order = new Order.Builder()
                    .addItem(laptop)
                    .addItem(mouse)
                    .shipTo(address)
                    .build();

            logger.log("Created " + order);
            paymentProcessor.pay(order.total());
            logger.log("Payment completed for order shipped to " + address);
        }
    }

    // ---------- 6. DECORATOR: adds behavior to networking code ----------
    interface NetworkService {
        void send(String message);
    }

    static class BasicNetworkService implements NetworkService {
        public void send(String message) {
            System.out.println("Sending over network: " + message);
        }
    }

    static class LoggingNetworkDecorator implements NetworkService {
        private final NetworkService wrapped;
        private final Logger logger = Logger.getInstance();

        public LoggingNetworkDecorator(NetworkService wrapped) {
            this.wrapped = wrapped;
        }

        public void send(String message) {
            logger.log("Preparing to send: " + message);
            wrapped.send(message);
            logger.log("Message sent successfully");
        }
    }

    // ---------- 7. COMPOSITE: models hierarchical data ----------
    interface CatalogItem {
        void print(String indent);
    }

    static class ProductItem implements CatalogItem {
        private final Product product;
        public ProductItem(Product product) { this.product = product; }
        public void print(String indent) {
            System.out.println(indent + "- " + product.getName() + " ($" + product.getPrice() + ")");
        }
    }

    static class Category implements CatalogItem {
        private final String name;
        private final List<CatalogItem> items = new ArrayList<>();

        public Category(String name) { this.name = name; }
        public void add(CatalogItem item) { items.add(item); }

        public void print(String indent) {
            System.out.println(indent + "+ " + name);
            for (CatalogItem item : items) {
                item.print(indent + "  ");
            }
        }
    }

    // ---------- 8. PROXY: lazy loading / access control ----------
    interface ReportGenerator {
        void generate();
    }

    static class RealReportGenerator implements ReportGenerator {
        public RealReportGenerator() {
            System.out.println("Generating expensive sales report...");
        }
        public void generate() {
            System.out.println("Sales report ready.");
        }
    }

    static class ReportProxy implements ReportGenerator {
        private RealReportGenerator realGenerator;

        public void generate() {
            if (realGenerator == null) {
                realGenerator = new RealReportGenerator(); // only created when actually needed
            }
            realGenerator.generate();
        }
    }

    // ---------- MAIN: everything working together ----------
    public static void main(String[] args) {
        Logger logger = Logger.getInstance(); // Singleton

        // Facade internally uses Factory + Builder + Adapter
        OrderFacade orderFacade = new OrderFacade();
        orderFacade.placeOrder("123 Main St");

        // Decorator wraps network sending with extra logging behavior
        NetworkService network = new LoggingNetworkDecorator(new BasicNetworkService());
        network.send("Order confirmation email");

        // Composite models a category tree containing products
        Category electronics = new Category("Electronics");
        electronics.add(new ProductItem(ProductFactory.create("laptop")));
        electronics.add(new ProductItem(ProductFactory.create("mouse")));
        System.out.println();
        electronics.print("");

        // Proxy delays report generation until it's actually requested
        System.out.println();
        logger.log("Report requested by admin");
        ReportGenerator report = new ReportProxy();
        report.generate(); // triggers real generation right now, not before
    }
}
