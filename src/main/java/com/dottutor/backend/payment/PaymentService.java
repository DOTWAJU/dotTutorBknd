package com.dottutor.backend.payment;

import com.dottutor.backend.common.exception.ResourceNotFoundException;
import com.dottutor.backend.payment.dto.CreatePaymentRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public Payment create(String studentEmail, CreatePaymentRequest request) {
        Payment payment = Payment.builder()
                .studentEmail(studentEmail)
                .amount(request.amount())
                .description(request.description())
                .tutorName(request.tutorName())
                .subject(request.subject())
                .lessons(request.lessons())
                .status("Completed")
                .date(Instant.now())
                .build();
        return paymentRepository.save(payment);
    }

    public List<Payment> findForStudent(String studentEmail) {
        return paymentRepository.findByStudentEmailIgnoreCaseOrderByDateDesc(studentEmail);
    }

    public Payment findById(String id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment", id));
    }
}
