package ua.railway.exceptions;

// Ієрархія виключень: Базовий клас для всіх помилок нашої системи
public class RailwaySystemException extends Exception {
    public RailwaySystemException(String message) {
        super(message);
    }
}