package decorator;

public class ExpressDeliveryDecorator extends OrderDecorator {

    public ExpressDeliveryDecorator(Order order) {
        super(order);
    }

    @Override
    public String getDescription() {
        return order.getDescription() + " + Express Delivery";
    }

    @Override
    public double getPrice() {
        return order.getPrice() + 20.0;
    }
}
