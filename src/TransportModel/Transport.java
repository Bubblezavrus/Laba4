package TransportModel;

import java.util.ArrayList;
import java.util.List;
import HumanModel.Human;

public class Transport<T extends Human> {
    private int maxSeats;
    private List<T> passengers;

    public Transport(int maxSeats) {
        this.maxSeats = maxSeats;
        this.passengers = new ArrayList<>();
    }

    public void addPassenger(T passenger) throws Exception {
        if (passengers.size() >= maxSeats) {
            throw new Exception("Усі місця зайняті!");
        }
        passengers.add(passenger);
        System.out.println(passenger.getName() + " сів у транспорт");
    }

    public void removePassenger(T passenger) throws Exception {
        if (!passengers.contains(passenger)) {
            throw new Exception(passenger.getName() + " не знаходиться у транспорті");
        }
        passengers.remove(passenger);
        System.out.println(passenger.getName() + " вийшов із транспорту");
    }

    public int getOccupiedSeats() {
        return passengers.size();
    }
    public int getFreeSeats() {
        return maxSeats - passengers.size();
    }
    @Override
    public String toString() {
        return getClass().getSimpleName() + " (зайнято: " + getOccupiedSeats() + "/" + maxSeats + ")";
    }
}
