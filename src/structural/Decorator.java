package structural;

public class Decorator {
    interface Coffee {
        String getDescription();
        double getCost();
    }

    static class SimpleCoffee implements Coffee {
        public String getDescription() { return "Coffee"; }
        public double getCost() { return 2.0; }
    }

    // Base decorator
    static abstract class CoffeeDecorator implements Coffee {
        protected final Coffee decoratedCoffee;

        public CoffeeDecorator(Coffee coffee) {
            this.decoratedCoffee = coffee;
        }
    }

    static class MilkDecorator extends CoffeeDecorator {
        public MilkDecorator(Coffee coffee) { super(coffee); }
        public String getDescription() { return decoratedCoffee.getDescription() + " + Milk"; }
        public double getCost() { return decoratedCoffee.getCost() + 0.5; }
    }

    static class SugarDecorator extends CoffeeDecorator {
        public SugarDecorator(Coffee coffee) { super(coffee); }
        public String getDescription() { return decoratedCoffee.getDescription() + " + Sugar"; }
        public double getCost() { return decoratedCoffee.getCost() + 0.25; }
    }

    static class WhipDecorator extends CoffeeDecorator {
        public WhipDecorator(Coffee coffee) { super(coffee); }
        public String getDescription() { return decoratedCoffee.getDescription() + " + Whip"; }
        public double getCost() { return decoratedCoffee.getCost() + 0.75; }
    }


    public static void main(String[] args) {
        Coffee order = new SimpleCoffee();
        order = new MilkDecorator(order);
        order = new SugarDecorator(order);
        order = new WhipDecorator(order);

        System.out.println(order.getDescription() + " -> $" + order.getCost());
    }

}
