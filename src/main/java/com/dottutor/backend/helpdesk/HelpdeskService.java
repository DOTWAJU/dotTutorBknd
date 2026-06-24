package com.dottutor.backend.helpdesk;

import com.dottutor.backend.common.exception.ResourceNotFoundException;
import com.dottutor.backend.helpdesk.dto.CreateTicketRequest;
import com.dottutor.backend.helpdesk.dto.RespondTicketRequest;
import com.dottutor.backend.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class HelpdeskService {

    private final HelpdeskRepository helpdeskRepository;

    public HelpdeskTicket create(User owner, CreateTicketRequest request) {
        HelpdeskTicket ticket = HelpdeskTicket.builder()
                .ticketNumber(generateTicketNumber())
                .ownerEmail(owner.getEmail())
                .ownerRole(owner.getRole().name().toLowerCase())
                .subject(request.subject())
                .category(request.category() == null ? "General Support" : request.category())
                .description(request.description())
                .priority(request.priority() == null ? "Medium" : request.priority())
                .status("Open")
                .build();
        return helpdeskRepository.save(ticket);
    }

    public List<HelpdeskTicket> findForOwner(String ownerEmail) {
        return helpdeskRepository.findByOwnerEmailIgnoreCaseOrderByCreatedAtDesc(ownerEmail);
    }

    public List<HelpdeskTicket> findAll() {
        return helpdeskRepository.findAll();
    }

    public HelpdeskTicket findById(String id) {
        return helpdeskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket", id));
    }

    public HelpdeskTicket updateStatus(String id, String status) {
        HelpdeskTicket ticket = findById(id);
        ticket.setStatus(status);
        return helpdeskRepository.save(ticket);
    }

    public HelpdeskTicket respond(String id, User author, RespondTicketRequest request) {
        HelpdeskTicket ticket = findById(id);
        ticket.getResponses().add(TicketResponse.builder()
                .author(author.getFullName())
                .authorRole(author.getRole().name().toLowerCase())
                .message(request.message())
                .createdAt(Instant.now())
                .build());
        if ("Open".equalsIgnoreCase(ticket.getStatus())) {
            ticket.setStatus("In Progress");
        }
        return helpdeskRepository.save(ticket);
    }

    private String generateTicketNumber() {
        return "DT-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }
}
