package decorator;

public class BasicOrder implements Order {

    @Override
    public String getDescription() {
        return "Basic Order";
    }

    @Override
    public double getPrice() {
        return 100.0;
    }
}
