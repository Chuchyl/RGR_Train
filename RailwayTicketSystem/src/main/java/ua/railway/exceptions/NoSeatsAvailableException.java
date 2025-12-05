package ua.railway.exceptions;

public class NoSeatsAvailableException extends RailwaySystemException {
    public NoSeatsAvailableException(String trainId) {
        super("No seats available on train: " + trainId);
    }
}