package adaptive_protection.monitor;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;

@Service
public class AlgorithmHistoryService {

    private static final int MAX_HISTORY = 100;

    private final LinkedList<AlgorithmHistory> history =
            new LinkedList<>();

    public synchronized void record(String algorithm) {

        // Avoid duplicate consecutive entries
        if (!history.isEmpty()
                && history.getFirst()
                .getAlgorithm()
                .equals(algorithm)) {
            return;
        }

        history.addFirst(
                new AlgorithmHistory(
                        LocalDateTime.now(),
                        algorithm
                )
        );

        if (history.size() > MAX_HISTORY) {
            history.removeLast();
        }
    }

    public List<AlgorithmHistory> getHistory() {
        return List.copyOf(history);
    }
}