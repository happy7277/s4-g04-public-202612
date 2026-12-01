package com.example.s4pipelinedemo.controller;

import java.util.Map;
import com.example.s4pipelinedemo.service.TicketService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
public class TicketController {
    private final TicketService service;

    public TicketController(TicketService service) { this.service = service; }

    @GetMapping("/api/tickets")
    public TicketService.PageResult tickets(@RequestParam(defaultValue = "1") int page,
                                           @RequestParam(defaultValue = "2") int size) {
        return service.page(page, size);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> invalidPage(IllegalArgumentException exception) {
        return Map.of("error", exception.getMessage());
    }
}
