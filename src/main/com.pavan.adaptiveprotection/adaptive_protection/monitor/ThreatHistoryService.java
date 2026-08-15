package adaptive_protection.monitor;

import adaptive_protection.threat.ThreatLevel;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;

@Service
public class ThreatHistoryService {

    private static final int MAX_HISTORY = 100;

    private final LinkedList<ThreatHistory> history =
            new LinkedList<>();

    public synchronized void record(ThreatLevel level) {

        // Avoid duplicate consecutive entries
        if (!history.isEmpty()
                && history.getFirst().getThreatLevel() == level) {
            return;
        }

        history.addFirst(
                new ThreatHistory(
                        LocalDateTime.now(),
                        level
                )
        );

        if (history.size() > MAX_HISTORY) {
            history.removeLast();
        }
    }

    public List<ThreatHistory> getHistory() {
        return List.copyOf(history);
    }
}