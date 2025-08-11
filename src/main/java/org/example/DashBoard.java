package org.example;

import java.util.HashMap;
import java.util.Map;

public class DashBoard {
    private static  DashBoard dashBoard =null;
    private Map<ParkingSpotEnum,Integer> freeParkingSpot;

    private DashBoard(){
        freeParkingSpot=new HashMap<>();
    }

    public static DashBoard getDashBoard(){
        if (dashBoard ==null){
            dashBoard =new DashBoard();
        }
        return dashBoard;
    }

    public Map<ParkingSpotEnum, Integer> getFreeParkingSpot() {
        return freeParkingSpot;
    }

    public void setFreeParkingSpot(Map<ParkingSpotEnum, Integer> freeParkingSpot) {
        this.freeParkingSpot = freeParkingSpot;
    }
}
