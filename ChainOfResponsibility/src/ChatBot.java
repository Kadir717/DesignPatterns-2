
public class ChatBot extends SupportHandler {

    @Override
    public boolean canHandle(Ticket t) {
        return t.getLevel() == 1;
    }

    @Override
    public void process(Ticket t) {
        System.out.println("[Bot] Tiket #" + t.getId()
                + " hal qilindi: " + t.getMessage());
    }
}
