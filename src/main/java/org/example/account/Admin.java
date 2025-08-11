package org.example.account;

import org.example.ParkingLot;

public class Admin extends Account{
    public Admin(String name, String email, String password) {
        super(name, email, password);
    }

    private ParkingLot parkingLot=ParkingLot.getParkingLot();

}
