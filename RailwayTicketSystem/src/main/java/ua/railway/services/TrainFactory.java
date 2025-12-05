package ua.railway.services;

import ua.railway.models.IntercityTrain;
import ua.railway.models.NightExpressTrain;
import ua.railway.models.Train;

public class TrainFactory {
    // Creates objects based on String type
    public static Train createTrain(String type, String id, String route, double price) {
        if (type.equalsIgnoreCase("Intercity")) {
            return new IntercityTrain(id, route, price);
        } else if (type.equalsIgnoreCase("NightExpress")) {
            return new NightExpressTrain(id, route, price);
        }
        throw new IllegalArgumentException("Unknown train type: " + type);
    }
}