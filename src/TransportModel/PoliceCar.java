package TransportModel;

import HumanModel.Human;
import HumanModel.Policeman;

public class PoliceCar extends Automobile<Policeman> {
    public PoliceCar (int seats) {
        super(seats);
    }
}