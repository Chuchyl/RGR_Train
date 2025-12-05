package ua.railway.models;

import ua.railway.exceptions.NoSeatsAvailableException;

public abstract class Train {
    protected String trainId;
    protected String routeName;
    protected double basePrice;
    protected int totalSeats;
    protected int bookedSeats;

    public Train(String trainId, String routeName, double basePrice, int totalSeats) {
        this.trainId = trainId;
        this.routeName = routeName;
        this.basePrice = basePrice;
        this.totalSeats = totalSeats;
        this.bookedSeats = 0;
    }

    public boolean hasSeats() {
        return bookedSeats < totalSeats;
    }

    public void bookSeat() throws NoSeatsAvailableException {
        if (!hasSeats()) {
            throw new NoSeatsAvailableException(trainId);
        }
        bookedSeats++;
    }

    // Polymorphism: Each subclass defines its own type
    public abstract String getTrainType();

    public String getTrainId() { return trainId; }
    public double getBasePrice() { return basePrice; }
}