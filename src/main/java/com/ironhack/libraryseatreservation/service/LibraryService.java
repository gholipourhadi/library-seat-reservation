package com.ironhack.libraryseatreservation.service;

import com.ironhack.libraryseatreservation.dto.LibraryResponse;
import com.ironhack.libraryseatreservation.dto.SeatResponse;
import com.ironhack.libraryseatreservation.exception.ResourceNotFoundException;
import com.ironhack.libraryseatreservation.model.ComputerSeat;
import com.ironhack.libraryseatreservation.model.Library;
import com.ironhack.libraryseatreservation.model.Seat;
import com.ironhack.libraryseatreservation.model.StudySeat;
import com.ironhack.libraryseatreservation.repository.LibraryRepository;
import com.ironhack.libraryseatreservation.repository.SeatRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibraryService {

    private final LibraryRepository libraryRepository;
    private final SeatRepository seatRepository;

    public LibraryService(LibraryRepository libraryRepository, SeatRepository seatRepository) {
        this.libraryRepository = libraryRepository;
        this.seatRepository = seatRepository;
    }

    public List<LibraryResponse> getAllLibraries() {
        List<Library> libraries = libraryRepository.findAll();
        if (libraries.isEmpty()) {
            throw new ResourceNotFoundException("No libraries found");
        }
        return libraries.stream()
                .map(library -> new LibraryResponse(library.getId(), library.getName(), library.getLocation(), library.getOpenTime(), library.getCloseTime()))
                .toList();
    }

    public List<SeatResponse> getSeatsByLibraryId(Long libraryId) {
        if (!libraryRepository.existsById(libraryId)) {
            throw new ResourceNotFoundException("Library not found");
        }

        return seatRepository.findByLibraryId(libraryId).stream()
                .map(this::toSeatResponse)
                .toList();
    }

    private SeatResponse toSeatResponse(Seat seat) {
        String seatType = "Seat";
        if (seat instanceof StudySeat) {
            seatType = "StudySeat";
        }
        if (seat instanceof ComputerSeat) {
            seatType = "ComputerSeat";
        }
        return new SeatResponse(seat.getId(), seat.getSeatNumber(), seat.getFloor(), seat.getAvailable(), seatType);
    }
}
