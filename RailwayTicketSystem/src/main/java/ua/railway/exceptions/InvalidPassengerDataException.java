package ua.railway.exceptions;

public class InvalidPassengerDataException extends RailwaySystemException {
    public InvalidPassengerDataException(String message) {
        super("Invalid passenger data: " + message);
    }
}