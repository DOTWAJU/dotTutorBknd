package com.dottutor.backend.tutor;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface TutorRepository extends MongoRepository<TutorProfile, String> {

    Optional<TutorProfile> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

    List<TutorProfile> findByStatus(TutorStatus status);

    List<TutorProfile> findByAcademicInfoSubjectsToTeachContainingIgnoreCase(String subject);
}
