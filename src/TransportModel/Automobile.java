package TransportModel;

import HumanModel.Human;

public class Automobile<T extends Human> extends Transport<T> {
    public Automobile(int seats) {
        super(seats);
    }
}
