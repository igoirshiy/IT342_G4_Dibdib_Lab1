package com.example.studentgradetracker.controller;

import com.example.studentgradetracker.dto.BookingRequest;
import com.example.studentgradetracker.dto.MessageResponse;
import com.example.studentgradetracker.entity.Booking;
import com.example.studentgradetracker.entity.User;
import com.example.studentgradetracker.repository.BookingRepository;
import com.example.studentgradetracker.repository.UserRepository;
import com.example.studentgradetracker.security.UserDetailsImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    BookingRepository bookingRepository;

    @Autowired
    UserRepository userRepository;

    @GetMapping
    public ResponseEntity<?> getUserBookings(Authentication authentication) {
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        List<Booking> bookings = bookingRepository.findByUserId(userDetails.getId());
        return ResponseEntity.ok(bookings);
    }

    @PostMapping
    public ResponseEntity<?> createBooking(@RequestBody BookingRequest bookingRequest, Authentication authentication) {
        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        
        User user = userRepository.findById(userDetails.getId())
                .orElseThrow(() -> new RuntimeException("Error: User not found."));

        Booking booking = new Booking(
            bookingRequest.getPetName(),
            bookingRequest.getPetType(),
            bookingRequest.getAppointmentDate(),
            bookingRequest.getDescription(),
            user
        );

        bookingRepository.save(booking);

        return ResponseEntity.ok(new MessageResponse("Booking created successfully!"));
    }
}
