package com.dottutor.backend.admin;

import com.dottutor.backend.admin.dto.AnalyticsResponse;
import com.dottutor.backend.admin.dto.UpdateTutorRequestStatusRequest;
import com.dottutor.backend.booking.BookingRepository;
import com.dottutor.backend.helpdesk.HelpdeskRepository;
import com.dottutor.backend.helpdesk.HelpdeskTicket;
import com.dottutor.backend.payment.Payment;
import com.dottutor.backend.payment.PaymentRepository;
import com.dottutor.backend.student.StudentProfile;
import com.dottutor.backend.student.StudentService;
import com.dottutor.backend.tutor.TutorProfile;
import com.dottutor.backend.tutor.TutorService;
import com.dottutor.backend.tutorrequest.TutorRequest;
import com.dottutor.backend.tutorrequest.TutorRequestService;
import com.dottutor.backend.user.Role;
import com.dottutor.backend.user.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Admin-only operations. Secured to ROLE_ADMIN by {@code SecurityConfig}. */
@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final StudentService studentService;
    private final TutorService tutorService;
    private final TutorRequestService tutorRequestService;
    private final HelpdeskRepository helpdeskRepository;
    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;

    @GetMapping("/students")
    public List<StudentProfile> students() {
        return studentService.findAll();
    }

    @GetMapping("/tutors")
    public List<TutorProfile> tutors() {
        return tutorService.findAll();
    }

    @GetMapping("/tutors/pending")
    public List<TutorProfile> pendingTutors() {
        return tutorService.findPending();
    }

    @PostMapping("/tutors/{id}/approve")
    public TutorProfile approveTutor(@PathVariable String id) {
        return tutorService.approve(id);
    }

    @PostMapping("/tutors/{id}/reject")
    public TutorProfile rejectTutor(@PathVariable String id) {
        return tutorService.reject(id);
    }

    @GetMapping("/tutor-requests")
    public List<TutorRequest> tutorRequests() {
        return tutorRequestService.findAll();
    }

    @PutMapping("/tutor-requests/{id}")
    public TutorRequest updateTutorRequest(
            @PathVariable String id,
            @Valid @RequestBody UpdateTutorRequestStatusRequest request) {
        return tutorRequestService.updateStatus(id, request.status(), request.tutorComment());
    }

    @GetMapping("/tickets")
    public List<HelpdeskTicket> tickets() {
        return helpdeskRepository.findAll();
    }

    @GetMapping("/analytics")
    public AnalyticsResponse analytics() {
        double totalRevenue = paymentRepository.findAll().stream()
                .filter(p -> "Completed".equalsIgnoreCase(p.getStatus()))
                .mapToDouble(Payment::getAmount)
                .sum();

        return new AnalyticsResponse(
                userRepository.countByRole(Role.STUDENT),
                userRepository.countByRole(Role.TUTOR),
                tutorService.findPending().size(),
                bookingRepository.count(),
                helpdeskRepository.count(),
                totalRevenue);
    }
}
