package com.ironhack.libraryseatreservation.controller;

import com.ironhack.libraryseatreservation.dto.LibraryResponse;
import com.ironhack.libraryseatreservation.dto.SeatResponse;
import com.ironhack.libraryseatreservation.service.LibraryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/libraries")
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping
    public List<LibraryResponse> getAllLibraries() {
        return libraryService.getAllLibraries();
    }

    @GetMapping("/{id}/seats")
    public List<SeatResponse> getSeatsByLibraryId(@PathVariable Long id) {
        return libraryService.getSeatsByLibraryId(id);
    }
}
