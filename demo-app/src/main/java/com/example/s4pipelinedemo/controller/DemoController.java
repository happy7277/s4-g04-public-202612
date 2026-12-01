package com.example.s4pipelinedemo.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/api/hello")
    public Map<String, String> hello() {
        return Map.of(
            "message", "hello from S4 Pipeline Demo",
            "service", "s4-pipeline-demo"
        );
    }

    @GetMapping("/api/smoke")
    public Map<String, String> smoke() {
        return Map.of(
            "status", "UP",
            "message", "smoke test passed",
            "service", "s4-pipeline-demo"
        );
    }
}
