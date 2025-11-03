import HumanModel.Human;
import TransportModel.Automobile;
import TransportModel.Bus;
import TransportModel.Transport;
import java.util.ArrayList;
import java.util.List;
import TransportModel.*;
import HumanModel.*;
import java.util.*;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws Exception {
        Bus bus = new Bus(5);
        Taxi taxi = new Taxi(2);
        PoliceCar policeCar = new PoliceCar(2);
        FireTruck fireTruck = new FireTruck(2);

        Human person = new Human("Матвій");
        Human person1 = new Human("Нікіта");
        Human person2 = new Human("Андрій");
        Firefigher fireman = new Firefigher("Олег");
        Policeman policeman = new Policeman("Богдан");

        System.out.println("=== Посадка пасажирів ===");
        bus.addPassenger(person);
        bus.addPassenger(fireman);
        System.out.println("Вільних місць у автобусі: " + bus.getFreeSeats());

        taxi.addPassenger(person);
        System.out.println("Вільних місць у таксі: " + taxi.getFreeSeats());

        fireTruck.addPassenger(fireman);
        System.out.println("Вільних місць у пожежній машині: " + fireTruck.getFreeSeats());

        policeCar.addPassenger(policeman);
        System.out.println("Вільних місць у поліцейській машині: " + policeCar.getFreeSeats());

        // === висадка пасажирів ===
        System.out.println("\n=== Висадка пасажирів ===");
        bus.removePassenger(fireman);
        System.out.println("Вільних місць у автобусі після висадки: " + bus.getFreeSeats());

        // спроба висадити пасажира, якого немає
        try {
            taxi.removePassenger(fireman); // тут викличеться Exception
        } catch (Exception e) {
            System.out.println("Помилка: " + e.getMessage());
        }

        // === фінальна інформація ===
        System.out.println("\n=== Поточний стан транспорту ===");
        System.out.println(bus);
        System.out.println(taxi);
        System.out.println(fireTruck);
        System.out.println(policeCar);
    }
}