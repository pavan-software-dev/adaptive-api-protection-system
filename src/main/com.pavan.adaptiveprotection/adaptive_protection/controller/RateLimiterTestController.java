package adaptive_protection.controller;

import adaptive_protection.limiter.fixedwindow.FixedWindowRateLimiter;
import adaptive_protection.model.RateLimitResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RateLimiterTestController {

    private final FixedWindowRateLimiter limiter;

    public RateLimiterTestController(FixedWindowRateLimiter limiter) {
        this.limiter = limiter;
    }

    @GetMapping("/limit-test")
    public String test() {

        RateLimitResult result = limiter.isAllowed("test-client");

        return "Allowed = " + result.isAllowed()
                + " | Request Count = " + result.getRequestCount();
    }
}