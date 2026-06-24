package com.dottutor.backend.payment;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PaymentRepository extends MongoRepository<Payment, String> {

    List<Payment> findByStudentEmailIgnoreCaseOrderByDateDesc(String studentEmail);
}
