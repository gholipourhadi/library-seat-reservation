package com.ironhack.libraryseatreservation.service;

import com.ironhack.libraryseatreservation.dto.UserResponse;
import com.ironhack.libraryseatreservation.exception.ResourceNotFoundException;
import com.ironhack.libraryseatreservation.model.User;
import com.ironhack.libraryseatreservation.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        return userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    public UserResponse getCurrentUserResponse() {
        User user = getCurrentUser();
        return new UserResponse(user.getId(), user.getName(), user.getEmail());
    }
}
