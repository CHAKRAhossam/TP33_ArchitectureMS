package com.example.demok8s.api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * REST Controller demonstrating Saga Pattern
 * Deployed on Kubernetes with configuration injection
 * @author CHAKRA Hossam
 */
@RestController
public class HelloController {

    @Value("${APP_MESSAGE:Hello from Spring Boot on Kubernetes}")
    private String appMessage;

    /**
     * Health check endpoint returning service status
     * @return Map with message and status
     */
    @GetMapping("/api/hello")
    public Map<String, String> hello() {
        return Map.of(
                "message", appMessage,
                "status", "OK"
        );
    }
}
