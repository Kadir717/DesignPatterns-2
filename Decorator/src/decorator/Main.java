package decorator;

public class Main {

    public static void main(String[] args) {

        Order order = new BasicOrder();

        System.out.println("decorator.Order: " + order.getDescription());
        System.out.println("Price: $" + order.getPrice());

        System.out.println("--------------------");

        order = new GiftWrapDecorator(order);

        System.out.println("decorator.Order: " + order.getDescription());
        System.out.println("Price: $" + order.getPrice());

        System.out.println("--------------------");

        order = new ExpressDeliveryDecorator(order);

        System.out.println("decorator.Order: " + order.getDescription());
        System.out.println("Price: $" + order.getPrice());
    }
}
