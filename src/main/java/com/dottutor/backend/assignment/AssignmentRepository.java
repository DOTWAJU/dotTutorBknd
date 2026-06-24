package com.dottutor.backend.assignment;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface AssignmentRepository extends MongoRepository<Assignment, String> {

    List<Assignment> findByStudentEmailIgnoreCaseOrderByCreatedAtDesc(String studentEmail);

    List<Assignment> findByTutorEmailIgnoreCaseOrderByCreatedAtDesc(String tutorEmail);
}
