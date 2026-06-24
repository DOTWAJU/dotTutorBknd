package com.dottutor.backend.helpdesk;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface HelpdeskRepository extends MongoRepository<HelpdeskTicket, String> {

    List<HelpdeskTicket> findByOwnerEmailIgnoreCaseOrderByCreatedAtDesc(String ownerEmail);

    List<HelpdeskTicket> findByCategory(String category);
}
