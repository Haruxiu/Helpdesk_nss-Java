package cz.cvut.fel.ear.helpdesk.kafka;

import java.time.format.DateTimeFormatter;

public class LogFormatter {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Formats a log message with the given level, source, and message.
     *
     * @param level   the log level (e.g., INFO, ERROR)
     * @param source  the source of the log (e.g., class name)
     * @param message the log message
     * @return a formatted log string
     */
    public static String format(String level, String source, String message) {
        String timestamp = java.time.LocalDateTime.now().format(formatter);
        return String.format("%s [%s] %s: %s", timestamp, level, source, message);
    }

    /**
     * Formats a log message as a JSON string with the given level, source, and message.
     *
     * @param level   the log level (e.g., INFO, ERROR)
     * @param source  the source of the log (e.g., class name)
     * @param message the log message
     * @return a formatted JSON string
     */
    public static String formatJson(String level, String source, String message) {
        String timestamp = java.time.Instant.now().toString();
        return String.format("{\"timestamp\":\"%s\",\"level\":\"%s\",\"source\":\"%s\",\"message\":\"%s\"}",
                timestamp, level, source, message);
    }

}
