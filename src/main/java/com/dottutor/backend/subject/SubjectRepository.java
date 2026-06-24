package com.dottutor.backend.subject;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface SubjectRepository extends MongoRepository<Subject, String> {

    boolean existsByName(String name);
}
