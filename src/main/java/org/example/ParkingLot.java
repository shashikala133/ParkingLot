package org.example;

import org.example.parkingspot.ParkingSpot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class ParkingLot {
    private String name;
    private List<EntrancePanel> entrancePanels;
    private List<ExitPanel> exitPanels;
    private DashBoard dashBoard;
    private Map<ParkingSpotEnum,List<ParkingSpot>> freeParkingSpots;
    private Map<ParkingSpotEnum,List<ParkingSpot>> occupiedParkingSpots;

    private static ParkingLot parkingLot=null;

    private ParkingLot(String name){
        this.name=name;
        this.entrancePanels=new ArrayList<>();
        this.exitPanels=new ArrayList<>();
        this.freeParkingSpots=new HashMap<>();
        this.occupiedParkingSpots=new HashMap<>();
        this.dashBoard=DashBoard.getDashBoard();
    }

    public ParkingLot getInstance(){
        if(parkingLot==null){
            parkingLot=new ParkingLot("abc");
        }
        return parkingLot;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<EntrancePanel> getEntrancePanels() {
        return entrancePanels;
    }

    public void setEntrancePanels(List<EntrancePanel> entrancePanels) {
        this.entrancePanels = entrancePanels;
    }

    public List<ExitPanel> getExitPanels() {
        return exitPanels;
    }

    public void setExitPanels(List<ExitPanel> exitPanels) {
        this.exitPanels = exitPanels;
    }

    public DashBoard getDashBoard() {
        return dashBoard;
    }

    public void setDashBoard(DashBoard dashBoard) {
        this.dashBoard = dashBoard;
    }

    public Map<ParkingSpotEnum, List<ParkingSpot>> getFreeParkingSpots() {
        return freeParkingSpots;
    }

    public void setFreeParkingSpots(Map<ParkingSpotEnum, List<ParkingSpot>> freeParkingSpots) {
        this.freeParkingSpots = freeParkingSpots;
    }

    public Map<ParkingSpotEnum, List<ParkingSpot>> getOccupiedParkingSpots() {
        return occupiedParkingSpots;
    }

    public void setOccupiedParkingSpots(Map<ParkingSpotEnum, List<ParkingSpot>> occupiedParkingSpots) {
        this.occupiedParkingSpots = occupiedParkingSpots;
    }

    public static ParkingLot getParkingLot() {
        return parkingLot;
    }

    public static void setParkingLot(ParkingLot parkingLot) {
        ParkingLot.parkingLot = parkingLot;
    }
}
