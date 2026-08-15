package adaptive_protection.event;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;

@Service
public class EventService {

    private static final int MAX_EVENTS = 100;

    private final LinkedList<SystemEvent> events =
            new LinkedList<>();

    public synchronized void addEvent(
            EventType type,
            String message) {

        events.addFirst(
                new SystemEvent(
                        LocalDateTime.now(),
                        type,
                        message
                )
        );

        if (events.size() > MAX_EVENTS) {
            events.removeLast();
        }
    }

    public List<SystemEvent> getEvents() {
        return List.copyOf(events);
    }
}