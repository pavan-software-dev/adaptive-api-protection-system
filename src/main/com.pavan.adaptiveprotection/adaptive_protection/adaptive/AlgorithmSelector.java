package adaptive_protection.adaptive;

import adaptive_protection.limiter.RateLimiter;
import adaptive_protection.limiter.fixedwindow.FixedWindowRateLimiter;
import adaptive_protection.limiter.slidingwindow.SlidingWindowRateLimiter;
import adaptive_protection.limiter.tokenbucket.TokenBucketRateLimiter;
import adaptive_protection.threat.ThreatLevel;
import org.springframework.stereotype.Component;

@Component
public class AlgorithmSelector {

    private final FixedWindowRateLimiter fixedWindowRateLimiter;
    private final SlidingWindowRateLimiter slidingWindowRateLimiter;
    private final TokenBucketRateLimiter tokenBucketRateLimiter;
    private final AdaptiveDecisionService adaptiveDecisionService;

    public AlgorithmSelector(
            FixedWindowRateLimiter fixedWindowRateLimiter,
            SlidingWindowRateLimiter slidingWindowRateLimiter,
            TokenBucketRateLimiter tokenBucketRateLimiter,
            AdaptiveDecisionService adaptiveDecisionService) {

        this.fixedWindowRateLimiter = fixedWindowRateLimiter;
        this.slidingWindowRateLimiter = slidingWindowRateLimiter;
        this.tokenBucketRateLimiter = tokenBucketRateLimiter;
        this.adaptiveDecisionService = adaptiveDecisionService;
    }

    public RateLimiter getRateLimiter(ThreatLevel threatLevel) {

        String algorithm =
                adaptiveDecisionService.chooseAlgorithm(threatLevel);

        System.out.println("Selected Algorithm : " + algorithm);

        switch (algorithm) {

            case "SLIDING_WINDOW":
                return slidingWindowRateLimiter;

            case "TOKEN_BUCKET":
                return tokenBucketRateLimiter;

            default:
                return fixedWindowRateLimiter;
        }
    }
}