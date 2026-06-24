package com.dottutor.backend.tutorrequest;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TutorRequestRepository extends MongoRepository<TutorRequest, String> {

    List<TutorRequest> findByStudentEmailIgnoreCaseOrderByCreatedAtDesc(String studentEmail);

    List<TutorRequest> findByStatus(String status);
}
