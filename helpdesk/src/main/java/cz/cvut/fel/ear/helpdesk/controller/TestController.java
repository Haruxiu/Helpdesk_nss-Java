package cz.cvut.fel.ear.helpdesk.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controller for testing purposes.
 */
@RestController
@RequestMapping("/api/v1/test")
public class TestController {
    @GetMapping
    public String test() {
        return "{\"message\": \"Authentication successful! You have accessed a protected endpoint.\"}";
    }
}
