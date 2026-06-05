package com.ironhack.libraryseatreservation.dto;

import java.time.LocalTime;

public class LibraryResponse {

    private Long id;
    private String name;
    private String location;
    private LocalTime openTime;
    private LocalTime closeTime;

    public LibraryResponse(Long id, String name, String location, LocalTime openTime, LocalTime closeTime) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.openTime = openTime;
        this.closeTime = closeTime;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public LocalTime getOpenTime() {
        return openTime;
    }

    public LocalTime getCloseTime() {
        return closeTime;
    }
}
