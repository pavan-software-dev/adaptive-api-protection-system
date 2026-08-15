package adaptive_protection.metrics;

import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class MetricsService {

    private final MetricsState state = new MetricsState();

    private final Set<String> activeClients = new HashSet<>();

    private long totalResponseTime = 0;

    public MetricsState getState() {
        return state;
    }

    public void incrementTotalRequests() {
        state.setTotalRequests(state.getTotalRequests() + 1);
    }

    public void incrementAllowedRequests() {
        state.setAllowedRequests(state.getAllowedRequests() + 1);
    }

    public void incrementBlockedRequests() {
        state.setBlockedRequests(state.getBlockedRequests() + 1);
    }

    public void registerClient(String ip) {

        activeClients.add(ip);

        state.setActiveClients(activeClients.size());
    }

    public void recordResponseTime(long responseTime) {

        totalResponseTime += responseTime;

        if (state.getTotalRequests() > 0) {

            state.setAverageResponseTime(
                    (double) totalResponseTime /
                            state.getTotalRequests()
            );
        }
    }
}