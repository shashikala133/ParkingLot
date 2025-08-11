package org.example.parkingspot;

import java.util.concurrent.atomic.AtomicInteger;

public abstract class ParkingSpot {
    private static final AtomicInteger x=new AtomicInteger(0);
    private int id;
    private int floorNum;
    private int amount;
    private Boolean isFree;

    public ParkingSpot(int floorNum, int amount) {
        this.id=x.incrementAndGet();
        this.floorNum = floorNum;
        this.amount = amount;
        this.isFree=true;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getFloorNum() {
        return floorNum;
    }

    public void setFloorNum(int floorNum) {
        this.floorNum = floorNum;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public Boolean getFree() {
        return isFree;
    }

    public void setFree(Boolean free) {
        isFree = free;
    }
}
