package org.example.parkingStrategy;

import org.example.ParkingSpotEnum;
import org.example.parkingspot.ParkingSpot;

public interface Strategy {

    ParkingSpot findParkingSpotStrategy(ParkingSpotEnum parkingSpotEnum);
}
