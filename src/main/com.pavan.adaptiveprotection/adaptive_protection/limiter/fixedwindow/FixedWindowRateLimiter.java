package adaptive_protection.limiter.fixedwindow;

import adaptive_protection.limiter.RateLimiter;
import adaptive_protection.model.RateLimitResult;
import adaptive_protection.service.RedisCounterService;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class FixedWindowRateLimiter implements RateLimiter {

    private final RedisCounterService redisCounterService;

    private static final long WINDOW_SIZE_SECONDS = 60;
    private static final long MAX_REQUESTS = 5;

    public FixedWindowRateLimiter(RedisCounterService redisCounterService) {
        this.redisCounterService = redisCounterService;
    }

    @Override
    public RateLimitResult isAllowed(String clientId) {

        String key = "rate_limit:" + clientId;

        Long count = redisCounterService.incrementRequestCount(key);

        System.out.println("=================================");
        System.out.println("Client : " + clientId);
        System.out.println("Redis Key : " + key);
        System.out.println("Request Count : " + count);

        if (count == 1L) {
            redisCounterService.setExpiry(key, WINDOW_SIZE_SECONDS);
            System.out.println("Expiry set to 60 seconds");
        }

        boolean allowed = count <= MAX_REQUESTS;

        System.out.println("Allowed : " + allowed);
        System.out.println("=================================");

        return new RateLimitResult(allowed, count);
    }
}