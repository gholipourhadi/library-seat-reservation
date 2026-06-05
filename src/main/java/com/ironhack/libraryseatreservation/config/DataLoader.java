package com.ironhack.libraryseatreservation.config;

import com.ironhack.libraryseatreservation.model.ComputerSeat;
import com.ironhack.libraryseatreservation.model.Library;
import com.ironhack.libraryseatreservation.model.StudySeat;
import com.ironhack.libraryseatreservation.repository.LibraryRepository;
import com.ironhack.libraryseatreservation.repository.SeatRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Component
public class DataLoader implements CommandLineRunner {

    private final LibraryRepository libraryRepository;
    private final SeatRepository seatRepository;

    public DataLoader(LibraryRepository libraryRepository, SeatRepository seatRepository) {
        this.libraryRepository = libraryRepository;
        this.seatRepository = seatRepository;
    }

    @Override
    public void run(String... args) {
        if (libraryRepository.count() > 0) {
            return;
        }

        Library centralLibrary = new Library("Central Library", "Main Street 10", LocalTime.of(8, 0), LocalTime.of(20, 0));
        Library scienceLibrary = new Library("Science Library", "Campus Road 5", LocalTime.of(9, 0), LocalTime.of(18, 0));

        libraryRepository.save(centralLibrary);
        libraryRepository.save(scienceLibrary);

        seatRepository.save(new StudySeat("A1", 1, true, centralLibrary, true));
        seatRepository.save(new StudySeat("A2", 1, true, centralLibrary, false));
        seatRepository.save(new ComputerSeat("C1", 2, true, centralLibrary, "iMac"));
        seatRepository.save(new ComputerSeat("C2", 2, true, scienceLibrary, "Windows PC"));
        seatRepository.save(new StudySeat("S1", 1, true, scienceLibrary, true));
    }
}
