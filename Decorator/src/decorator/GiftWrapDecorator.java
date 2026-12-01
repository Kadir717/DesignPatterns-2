package decorator;

public class GiftWrapDecorator extends OrderDecorator {

    public GiftWrapDecorator(Order order) {
        super(order);
    }

    @Override
    public String getDescription() {
        return order.getDescription() + " + Gift Wrap";
    }

    @Override
    public double getPrice() {
        return order.getPrice() + 10.0;
    }
}
