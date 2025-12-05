package ua.railway.services;

import ua.railway.exceptions.InvalidPassengerDataException;
import ua.railway.exceptions.RailwaySystemException;
import ua.railway.models.Passenger;
import ua.railway.models.Ticket;
import ua.railway.models.Train;
import ua.railway.patterns.observers.Observer;
import ua.railway.patterns.strategies.PricingStrategy;
import ua.railway.patterns.strategies.StandardPricingStrategy;
import ua.railway.patterns.strategies.StudentPricingStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class RailwaySystem {
    // Singleton Instance
    private static RailwaySystem instance;

    private List<Train> trains;
    private List<Observer> observers;

    private RailwaySystem() {
        trains = new ArrayList<>();
        observers = new ArrayList<>();
        // Init some dummy data
        trains.add(TrainFactory.createTrain("Intercity", "IC705", "Kyiv - Lviv", 800.0));
        trains.add(TrainFactory.createTrain("NightExpress", "NE001", "Kyiv - Kharkiv", 600.0));
    }

    public static synchronized RailwaySystem getInstance() {
        if (instance == null) {
            instance = new RailwaySystem();
        }
        return instance;
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    private void notifyObservers(String message) {
        for (Observer obs : observers) {
            obs.update(message);
        }
    }

    public Train findTrain(String trainId) {
        return trains.stream()
                .filter(t -> t.getTrainId().equals(trainId))
                .findFirst()
                .orElse(null);
    }

    // Main Operation (Controller GRASP)
    public Ticket buyTicket(String trainId, String passengerName, String docId, boolean isStudent)
            throws RailwaySystemException {

        Train train = findTrain(trainId);
        if (train == null) {
            throw new RailwaySystemException("Train not found with ID: " + trainId);
        }

        if (passengerName == null || passengerName.trim().isEmpty()) {
            throw new InvalidPassengerDataException("Name cannot be empty");
        }

        Passenger p = new Passenger(passengerName, docId);

        // Choose Strategy
        PricingStrategy strategy = isStudent ? new StudentPricingStrategy() : new StandardPricingStrategy();

        // Build Ticket
        Ticket ticket = new Ticket.TicketBuilder(UUID.randomUUID().toString(), train, p)
                .withPricingStrategy(strategy)
                .build();

        notifyObservers("Ticket bought for " + passengerName + " on train " + trainId);
        return ticket;
    }
}