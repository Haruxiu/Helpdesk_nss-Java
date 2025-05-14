package cz.cvut.fel.ear.helpdesk.service.kafka;

import java.time.format.DateTimeFormatter;

public class LogFormatter {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");


    public static String format(String level, String source, String message) {
        String timestamp = java.time.LocalDateTime.now().format(formatter);
        return String.format("%s [%s] %s: %s", timestamp, level, source, message);
    }
}
