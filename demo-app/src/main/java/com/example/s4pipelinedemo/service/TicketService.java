package com.example.s4pipelinedemo.service;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TicketService {
    private final List<String> tickets = List.of("ticket-001", "ticket-002", "ticket-003", "ticket-004", "ticket-005");

    public PageResult page(int page, int size) {
        if (page < 1 || size < 1 || size > 100) {
            throw new IllegalArgumentException("page must be positive and size must be between 1 and 100");
        }
        long offset = ((long) page - 1) * size;
        int from = (int) Math.min(offset, tickets.size());
        int to = Math.min(from + size, tickets.size());
        return new PageResult(tickets.size(), page, size, tickets.subList(from, to));
    }

    public record PageResult(int total, int page, int size, List<String> items) { }
}
