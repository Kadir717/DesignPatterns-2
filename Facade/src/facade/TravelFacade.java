package facade;

public class TravelFacade {

    private FlightBooking flight;
    private HotelBooking hotel;
    private TransportBooking transport;

    public TravelFacade() {
        flight = new FlightBooking();
        hotel = new HotelBooking();
        transport = new TransportBooking();
    }

    public void bookCompleteTrip(String destination) {
        System.out.println("Booking your trip to " + destination);
        flight.bookFlight(destination);
        hotel.bookHotel(destination);
        transport.bookTransport(destination);
        System.out.println("Trip booking completed!");
    }
}
