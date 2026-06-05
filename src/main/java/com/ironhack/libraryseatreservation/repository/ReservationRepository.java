package com.ironhack.libraryseatreservation.repository;

import com.ironhack.libraryseatreservation.model.Reservation;
import com.ironhack.libraryseatreservation.model.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByUserId(Long userId);
    List<Reservation> findBySeatIdAndReservationDateAndStatus(Long seatId, LocalDate reservationDate, ReservationStatus status);
}
