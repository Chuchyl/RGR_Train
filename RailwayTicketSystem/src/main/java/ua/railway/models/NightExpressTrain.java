package ua.railway.models;

public class NightExpressTrain extends Train {
    public NightExpressTrain(String id, String route, double price) {
        super(id, route, price, 50); // Less seats in sleeper train
    }

    @Override
    public String getTrainType() {
        return "Night Sleeper";
    }
}