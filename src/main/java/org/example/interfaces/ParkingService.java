package org.example.interfaces;

import org.example.ParkingTicket;
import org.example.vehicle.Vehicle;

public interface ParkingService {

    ParkingTicket entrnace(Vehicle vehicle);
    void exit(ParkingTicket parkingTicket, Vehicle vehicle);
}
