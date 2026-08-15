package adaptive_protection.limiter.tokenbucket;

import adaptive_protection.limiter.RateLimiter;
import adaptive_protection.model.RateLimitResult;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class TokenBucketRateLimiter implements RateLimiter {

    private static final int CAPACITY = 5;
    private static final int REFILL_TOKENS = 1;
    private static final long REFILL_INTERVAL = 1000;

    private final Map<String, Bucket> buckets = new ConcurrentHashMap<>();

    @Override
    public RateLimitResult isAllowed(String clientId) {

        Bucket bucket = buckets.computeIfAbsent(clientId,
                k -> new Bucket(CAPACITY, System.currentTimeMillis()));

        synchronized (bucket) {

            long now = System.currentTimeMillis();
            long elapsed = now - bucket.lastRefillTime;

            long tokensToAdd = (elapsed / REFILL_INTERVAL) * REFILL_TOKENS;

            if (tokensToAdd > 0) {
                bucket.tokens = Math.min(CAPACITY, bucket.tokens + (int) tokensToAdd);
                bucket.lastRefillTime = now;
            }

            boolean allowed;

            if (bucket.tokens > 0) {
                bucket.tokens--;
                allowed = true;
            } else {
                allowed = false;
            }

            long requestCount = CAPACITY - bucket.tokens;

            return new RateLimitResult(allowed, requestCount);
        }
    }

    private static class Bucket {

        int tokens;
        long lastRefillTime;

        Bucket(int tokens, long lastRefillTime) {
            this.tokens = tokens;
            this.lastRefillTime = lastRefillTime;
        }
    }
}