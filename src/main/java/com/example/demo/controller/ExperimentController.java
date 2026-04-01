package com.example.demo.controller;

import com.example.demo.service.ExperimentService;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
public class ExperimentController {
    private final ExperimentService experimentService;

    public ExperimentController(ExperimentService experimentService) {
        this.experimentService = experimentService;
    }

    @GetMapping("/experiment")
    public Map<String, Object> getExperiment(@RequestParam("user_id") String userId) {
        String variant = experimentService.getVariant(userId);
        return Map.of(
            "user_id", userId,
            "variant", variant,
            "config", Map.of("theme", variant.equals("control") ? "light" : "dark")
        );
    }
}