package adaptive_protection.limiter;

import adaptive_protection.model.RateLimitResult;

public interface RateLimiter {

    RateLimitResult isAllowed(String clientId);
}