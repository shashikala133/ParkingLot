package org.example;

import org.example.parkingspot.CompactParkingSpot;
import org.example.parkingspot.LargeParkingSpot;
import org.example.parkingspot.MiniParkingSpot;

public enum ParkingSpotEnum {
    COMPACT(CompactParkingSpot.class),
    MINI(MiniParkingSpot.class),
    LARGE(LargeParkingSpot.class);

    private Class parkigSpot;

    ParkingSpotEnum(Class parkigSpot){
        this.parkigSpot=parkigSpot;
    }

    public Class getParkigSpot(){
        return this.parkigSpot;
    }

}
