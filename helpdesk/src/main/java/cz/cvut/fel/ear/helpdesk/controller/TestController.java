package cz.cvut.fel.ear.helpdesk.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for testing purposes.
 */
@RestController
@Slf4j
@RequestMapping("/api/v1/test")
public class TestController {
    @GetMapping
    public String test() {
        log.info("Test endpoint accessed");
        return "{\"message\": \"Authentication successful! You have accessed a protected endpoint.\"}";
    }
}
