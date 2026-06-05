package com.ironhack.libraryseatreservation.dto;

public class SeatResponse {

    private Long id;
    private String seatNumber;
    private Integer floor;
    private Boolean available;
    private String seatType;

    public SeatResponse(Long id, String seatNumber, Integer floor, Boolean available, String seatType) {
        this.id = id;
        this.seatNumber = seatNumber;
        this.floor = floor;
        this.available = available;
        this.seatType = seatType;
    }

    public Long getId() {
        return id;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public Integer getFloor() {
        return floor;
    }

    public Boolean getAvailable() {
        return available;
    }

    public String getSeatType() {
        return seatType;
    }
}
