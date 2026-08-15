package adaptive_protection.event;

import java.time.LocalDateTime;

public class SystemEvent {

    private LocalDateTime timestamp;

    private EventType type;

    private String message;

    public SystemEvent() {
    }

    public SystemEvent(
            LocalDateTime timestamp,
            EventType type,
            String message) {

        this.timestamp = timestamp;
        this.type = type;
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public EventType getType() {
        return type;
    }

    public void setType(EventType type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}