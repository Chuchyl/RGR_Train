package ua.railway.models;

import ua.railway.exceptions.NoSeatsAvailableException;
import ua.railway.patterns.strategies.PricingStrategy;
import ua.railway.patterns.strategies.StandardPricingStrategy;

public class Ticket {
    private String ticketId;
    private Train train;
    private Passenger passenger;
    private double finalPrice;

    // Private constructor used by Builder
    private Ticket(TicketBuilder builder) {
        this.ticketId = builder.ticketId;
        this.train = builder.train;
        this.passenger = builder.passenger;
        this.finalPrice = builder.finalPrice;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ID='" + ticketId + '\'' +
                ", Train=" + train.getTrainType() + " (" + train.getTrainId() + ")" +
                ", Passenger=" + passenger.getName() +
                ", Price=" + finalPrice +
                '}';
    }

    // --- Inner Class: Builder Pattern ---
    public static class TicketBuilder {
        private String ticketId;
        private Train train;
        private Passenger passenger;
        private double finalPrice;
        private PricingStrategy pricingStrategy = new StandardPricingStrategy(); // Default

        public TicketBuilder(String ticketId, Train train, Passenger passenger) {
            this.ticketId = ticketId;
            this.train = train;
            this.passenger = passenger;
        }

        public TicketBuilder withPricingStrategy(PricingStrategy strategy) {
            this.pricingStrategy = strategy;
            return this;
        }

        public Ticket build() throws NoSeatsAvailableException {
            train.bookSeat(); // Logic inside creation
            this.finalPrice = pricingStrategy.calculatePrice(train.getBasePrice());
            return new Ticket(this);
        }
    }
}