package com.dottutor.backend.booking;

import com.dottutor.backend.booking.dto.CreateBookingRequest;
import com.dottutor.backend.security.CurrentUserProvider;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
    private final CurrentUserProvider currentUserProvider;

    @GetMapping
    public List<Booking> myBookings() {
        return bookingService.findForStudent(currentUserProvider.getCurrentEmail());
    }

    @PostMapping
    public ResponseEntity<Booking> create(@Valid @RequestBody CreateBookingRequest request) {
        Booking booking = bookingService.create(currentUserProvider.getCurrentEmail(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(booking);
    }

    @GetMapping("/{id}")
    public Booking getById(@PathVariable String id) {
        return bookingService.findById(id);
    }

    @PostMapping("/{id}/complete")
    public Booking completeLesson(@PathVariable String id, @RequestParam(required = false) String date) {
        return bookingService.markLessonComplete(currentUserProvider.getCurrentEmail(), id, date);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        bookingService.delete(currentUserProvider.getCurrentEmail(), id);
        return ResponseEntity.noContent().build();
    }
}
