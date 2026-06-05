package com.ironhack.libraryseatreservation.model;

import jakarta.persistence.Entity;

@Entity
public class StudySeat extends Seat {

    private Boolean hasDeskLamp;

    public StudySeat() {
    }

    public StudySeat(String seatNumber, Integer floor, Boolean available, Library library, Boolean hasDeskLamp) {
        super(seatNumber, floor, available, library);
        this.hasDeskLamp = hasDeskLamp;
    }

    public Boolean getHasDeskLamp() {
        return hasDeskLamp;
    }

    public void setHasDeskLamp(Boolean hasDeskLamp) {
        this.hasDeskLamp = hasDeskLamp;
    }
}
