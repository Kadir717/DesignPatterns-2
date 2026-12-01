
public class Operator extends SupportHandler {

    @Override
    public boolean canHandle(Ticket t) {
        return t.getLevel() == 2;
    }

    @Override
    public void process(Ticket t) {
        System.out.println("[Operator] Tiket #" + t.getId()
                + " hal qilindi: " + t.getMessage());
    }
}
