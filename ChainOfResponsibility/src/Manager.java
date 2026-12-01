
public class Manager extends SupportHandler {

    @Override
    public boolean canHandle(Ticket t) {
        return t.getLevel() == 3;
    }

    @Override
    public void process(Ticket t) {
        System.out.println("[Menejer] Tiket #" + t.getId()
                + " hal qilindi: " + t.getMessage());
    }
}
