package com.ironhack.libraryseatreservation.controller;

import com.ironhack.libraryseatreservation.dto.ReservationResponse;
import com.ironhack.libraryseatreservation.dto.UserResponse;
import com.ironhack.libraryseatreservation.service.ReservationService;
import com.ironhack.libraryseatreservation.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final ReservationService reservationService;

    public UserController(UserService userService, ReservationService reservationService) {
        this.userService = userService;
        this.reservationService = reservationService;
    }

    @GetMapping("/me")
    public UserResponse getCurrentUser() {
        return userService.getCurrentUserResponse();
    }

    @GetMapping("/me/reservations")
    public List<ReservationResponse> getCurrentUserReservations() {
        return reservationService.getCurrentUserReservations();
    }
}
