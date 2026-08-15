package adaptive_protection.limiter.slidingwindow;

import adaptive_protection.limiter.RateLimiter;
import adaptive_protection.model.RateLimitResult;
import adaptive_protection.service.RedisCounterService;
import org.springframework.stereotype.Component;

@Component
public class SlidingWindowRateLimiter implements RateLimiter {

    private final RedisCounterService redisCounterService;

    private static final long WINDOW_SIZE_SECONDS = 60;
    private static final long MAX_REQUESTS = 5;

    public SlidingWindowRateLimiter(RedisCounterService redisCounterService) {
        this.redisCounterService = redisCounterService;
    }

    @Override
    public RateLimitResult isAllowed(String clientId) {

        String key = "sliding_window:" + clientId;

        long currentTime = System.currentTimeMillis();
        long windowStart = currentTime - (WINDOW_SIZE_SECONDS * 1000);

        // Remove expired requests
        redisCounterService.removeOldTimestamps(key, windowStart);

        // Count current requests
        Long count = redisCounterService.getRequestCountInWindow(key);

        // Store current request
        redisCounterService.addRequestTimestamp(key, currentTime);

        // Set expiry
        redisCounterService.setSlidingWindowExpiry(key, WINDOW_SIZE_SECONDS);

        // Updated request count after adding current request
        count++;

        boolean allowed = count <= MAX_REQUESTS;

        return new RateLimitResult(allowed, count);
    }
}