package com.ironhack.libraryseatreservation.dto;

import com.ironhack.libraryseatreservation.model.ReservationStatus;

import java.time.LocalDate;
import java.time.LocalTime;

public class ReservationResponse {

    private Long id;
    private String libraryName;
    private String seatNumber;
    private LocalDate reservationDate;
    private LocalTime startTime;
    private LocalTime endTime;
    private ReservationStatus status;

    public ReservationResponse(Long id, String libraryName, String seatNumber, LocalDate reservationDate, LocalTime startTime, LocalTime endTime, ReservationStatus status) {
        this.id = id;
        this.libraryName = libraryName;
        this.seatNumber = seatNumber;
        this.reservationDate = reservationDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getLibraryName() {
        return libraryName;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public ReservationStatus getStatus() {
        return status;
    }
}
