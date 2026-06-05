package com.ironhack.libraryseatreservation.service;

import com.ironhack.libraryseatreservation.dto.ReservationRequest;
import com.ironhack.libraryseatreservation.dto.ReservationResponse;
import com.ironhack.libraryseatreservation.dto.ReservationUpdateRequest;
import com.ironhack.libraryseatreservation.exception.BadRequestException;
import com.ironhack.libraryseatreservation.exception.ConflictException;
import com.ironhack.libraryseatreservation.exception.ResourceNotFoundException;
import com.ironhack.libraryseatreservation.model.Reservation;
import com.ironhack.libraryseatreservation.model.ReservationStatus;
import com.ironhack.libraryseatreservation.model.Seat;
import com.ironhack.libraryseatreservation.model.User;
import com.ironhack.libraryseatreservation.repository.ReservationRepository;
import com.ironhack.libraryseatreservation.repository.SeatRepository;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;

@Service
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final SeatRepository seatRepository;
    private final UserService userService;

    public ReservationService(ReservationRepository reservationRepository, SeatRepository seatRepository, UserService userService) {
        this.reservationRepository = reservationRepository;
        this.seatRepository = seatRepository;
        this.userService = userService;
    }

    public ReservationResponse createReservation(ReservationRequest request) {
        validateTime(request.getStartTime(), request.getEndTime());

        User user = userService.getCurrentUser();
        Seat seat = seatRepository.findById(request.getSeatId())
                .orElseThrow(() -> new ResourceNotFoundException("Seat not found"));

        if (hasOverlap(seat.getId(), request.getReservationDate(), request.getStartTime(), request.getEndTime(), null)) {
            throw new ConflictException("Seat is already reserved");
        }

        Reservation reservation = new Reservation(
                request.getReservationDate(),
                request.getStartTime(),
                request.getEndTime(),
                ReservationStatus.ACTIVE,
                user,
                seat
        );

        return toReservationResponse(reservationRepository.save(reservation));
    }

    public List<ReservationResponse> getCurrentUserReservations() {
        User user = userService.getCurrentUser();
        return reservationRepository.findByUserId(user.getId()).stream()
                .map(this::toReservationResponse)
                .toList();
    }

    public ReservationResponse updateReservation(Long reservationId, ReservationUpdateRequest request) {
        validateTime(request.getStartTime(), request.getEndTime());

        User user = userService.getCurrentUser();
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found"));

        validateReservationOwner(reservation, user);

        if (reservation.getStatus() != ReservationStatus.ACTIVE) {
            throw new BadRequestException("Only active reservations can be updated");
        }

        if (hasOverlap(reservation.getSeat().getId(), reservation.getReservationDate(), request.getStartTime(), request.getEndTime(), reservation.getId())) {
            throw new ConflictException("Seat is already reserved for this time");
        }

        reservation.setStartTime(request.getStartTime());
        reservation.setEndTime(request.getEndTime());

        return toReservationResponse(reservationRepository.save(reservation));
    }

    public void cancelReservation(Long reservationId) {
        User user = userService.getCurrentUser();
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found"));

        validateReservationOwner(reservation, user);
        reservation.setStatus(ReservationStatus.CANCELLED);
        reservationRepository.save(reservation);
    }

    private void validateReservationOwner(Reservation reservation, User user) {
        if (!reservation.getUser().getId().equals(user.getId())) {
            throw new BadRequestException("You cannot access reservations of other users");
        }
    }

    private void validateTime(LocalTime startTime, LocalTime endTime) {
        if (!startTime.isBefore(endTime)) {
            throw new BadRequestException("Start time must be before end time");
        }
    }

    private boolean hasOverlap(Long seatId, java.time.LocalDate reservationDate, LocalTime startTime, LocalTime endTime, Long ignoredReservationId) {
        List<Reservation> reservations = reservationRepository.findBySeatIdAndReservationDateAndStatus(seatId, reservationDate, ReservationStatus.ACTIVE);

        return reservations.stream()
                .filter(reservation -> ignoredReservationId == null || !reservation.getId().equals(ignoredReservationId))
                .anyMatch(reservation -> startTime.isBefore(reservation.getEndTime()) && endTime.isAfter(reservation.getStartTime()));
    }

    private ReservationResponse toReservationResponse(Reservation reservation) {
        return new ReservationResponse(
                reservation.getId(),
                reservation.getSeat().getLibrary().getName(),
                reservation.getSeat().getSeatNumber(),
                reservation.getReservationDate(),
                reservation.getStartTime(),
                reservation.getEndTime(),
                reservation.getStatus()
        );
    }
}
