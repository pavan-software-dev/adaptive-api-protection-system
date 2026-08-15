package adaptive_protection.monitor;

import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TrafficMonitorService {

    private final ConcurrentHashMap<String, AtomicLong> requestCounts =
            new ConcurrentHashMap<>();

    public long increment(String clientId) {

        return requestCounts
                .computeIfAbsent(clientId, k -> new AtomicLong(0))
                .incrementAndGet();
    }

    public long getRequestCount(String clientId) {

        AtomicLong count = requestCounts.get(clientId);

        return count == null ? 0 : count.get();
    }

    public void reset(String clientId) {

        requestCounts.remove(clientId);
    }
}