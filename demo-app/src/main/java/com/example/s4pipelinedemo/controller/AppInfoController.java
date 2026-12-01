package com.example.s4pipelinedemo.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.info.BuildProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppInfoController {
    private final BuildProperties build;
    private final String environment;

    public AppInfoController(BuildProperties build, @Value("${demo.environment:local}") String environment) {
        this.build = build;
        this.environment = environment;
    }

    @GetMapping("/api/info")
    public Map<String, String> info() {
        return Map.of("service", "s4-pipeline-demo", "version", build.getVersion(), "environment", environment);
    }
}
