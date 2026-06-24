package com.dottutor.backend.helpdesk;

import com.dottutor.backend.helpdesk.dto.CreateTicketRequest;
import com.dottutor.backend.helpdesk.dto.RespondTicketRequest;
import com.dottutor.backend.security.CurrentUserProvider;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
@RequiredArgsConstructor
public class HelpdeskController {

    private final HelpdeskService helpdeskService;
    private final CurrentUserProvider currentUserProvider;

    @GetMapping
    public List<HelpdeskTicket> myTickets() {
        return helpdeskService.findForOwner(currentUserProvider.getCurrentEmail());
    }

    @PostMapping
    public ResponseEntity<HelpdeskTicket> create(@Valid @RequestBody CreateTicketRequest request) {
        HelpdeskTicket ticket = helpdeskService.create(currentUserProvider.getCurrentUser(), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ticket);
    }

    @GetMapping("/{id}")
    public HelpdeskTicket getById(@PathVariable String id) {
        return helpdeskService.findById(id);
    }

    @PutMapping("/{id}/status")
    public HelpdeskTicket updateStatus(@PathVariable String id, @RequestParam String status) {
        return helpdeskService.updateStatus(id, status);
    }

    @PostMapping("/{id}/respond")
    public HelpdeskTicket respond(@PathVariable String id, @Valid @RequestBody RespondTicketRequest request) {
        return helpdeskService.respond(id, currentUserProvider.getCurrentUser(), request);
    }
}
