package org.example.interfaces;

import org.example.ParkingSpotEnum;
import org.example.parkingspot.ParkingSpot;

public interface ParkingSpotService {

    ParkingSpot create(ParkingSpotEnum parkingSpotEnum, Integer floor);
}
