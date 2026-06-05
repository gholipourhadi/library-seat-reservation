package com.ironhack.libraryseatreservation.model;

import jakarta.persistence.Entity;

@Entity
public class ComputerSeat extends Seat {

    private String computerType;

    public ComputerSeat() {
    }

    public ComputerSeat(String seatNumber, Integer floor, Boolean available, Library library, String computerType) {
        super(seatNumber, floor, available, library);
        this.computerType = computerType;
    }

    public String getComputerType() {
        return computerType;
    }

    public void setComputerType(String computerType) {
        this.computerType = computerType;
    }
}
