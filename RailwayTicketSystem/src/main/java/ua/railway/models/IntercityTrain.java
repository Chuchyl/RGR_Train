package ua.railway.models;

public class IntercityTrain extends Train {
    public IntercityTrain(String id, String route, double price) {
        super(id, route, price, 100); // Intercity usually has more seats
    }

    @Override
    public String getTrainType() {
        return "Intercity High-Speed";
    }
}