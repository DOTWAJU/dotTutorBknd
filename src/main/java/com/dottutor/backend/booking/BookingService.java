package com.dottutor.backend.booking;

import com.dottutor.backend.booking.dto.CreateBookingRequest;
import com.dottutor.backend.common.exception.BadRequestException;
import com.dottutor.backend.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;

    public Booking create(String studentEmail, CreateBookingRequest request) {
        Booking booking = Booking.builder()
                .studentEmail(studentEmail)
                .tutor(request.tutor())
                .lessonTopic(request.lessonTopic())
                .language(request.language())
                .description(request.description())
                .selectedDates(request.selectedDates() == null ? new ArrayList<>() : request.selectedDates())
                .dateTimeSlots(request.dateTimeSlots())
                .costPerLesson(request.costPerLesson())
                .duration(request.duration())
                .totalCost(request.totalCost())
                .status("upcoming")
                .bookingDate(Instant.now())
                .build();
        return bookingRepository.save(booking);
    }

    public List<Booking> findForStudent(String studentEmail) {
        return bookingRepository.findByStudentEmailIgnoreCaseOrderByBookingDateDesc(studentEmail);
    }

    public Booking findById(String id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking", id));
    }

    public Booking markLessonComplete(String studentEmail, String id, String date) {
        Booking booking = findOwned(studentEmail, id);
        if (date != null && !booking.getCompletedDates().contains(date)) {
            booking.getCompletedDates().add(date);
            booking.setCompletedCount(booking.getCompletedDates().size());
        }
        if (booking.getCompletedCount() >= booking.getDuration() && booking.getDuration() > 0) {
            booking.setStatus("completed");
        }
        return bookingRepository.save(booking);
    }

    public void delete(String studentEmail, String id) {
        bookingRepository.delete(findOwned(studentEmail, id));
    }

    private Booking findOwned(String studentEmail, String id) {
        Booking booking = findById(id);
        if (!booking.getStudentEmail().equalsIgnoreCase(studentEmail)) {
            throw new BadRequestException("This booking does not belong to the current user");
        }
        return booking;
    }
}
