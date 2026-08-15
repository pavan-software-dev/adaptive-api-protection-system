package adaptive_protection.model;

public class RateLimitResult {

    private final boolean allowed;
    private final long requestCount;

    public RateLimitResult(boolean allowed, long requestCount) {
        this.allowed = allowed;
        this.requestCount = requestCount;
    }

    public boolean isAllowed() {
        return allowed;
    }

    public long getRequestCount() {
        return requestCount;
    }
}