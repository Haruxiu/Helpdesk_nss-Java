package cz.cvut.fel.ear.helpdesk.kafka;

import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;
public class LogFormatter {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static String format(String level, String source, String message) {
        String timestamp = java.time.LocalDateTime.now().format(formatter);
        return String.format("%s [%s] %s: %s", timestamp, level, source, message);
    }
    public static String formatJson(String level, String source, String message) {
        String timestamp = java.time.Instant.now().toString();
        return String.format("{\"timestamp\":\"%s\",\"level\":\"%s\",\"source\":\"%s\",\"message\":\"%s\"}",
                timestamp, level, source, message);
    }

}
