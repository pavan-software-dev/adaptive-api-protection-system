package adaptive_protection.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisCounterService {

    private final RedisTemplate<String, Object> redisTemplate;

    public RedisCounterService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    /**
     * Increment request count for Fixed Window.
     */
    public Long incrementRequestCount(String key) {

        return redisTemplate.opsForValue().increment(key);
    }

    /**
     * Set expiration time.
     */
    public void setExpiry(String key, long seconds) {

        redisTemplate.expire(key, seconds, TimeUnit.SECONDS);
    }

    /**
     * TEMPORARY METHOD
     * We are bypassing Redis read because of the serialization issue.
     */
    public Long getRequestCount(String key) {

        return 0L;
    }

    // ==========================================================
    // Sliding Window Redis Operations (Sorted Set)
    // ==========================================================

    /**
     * Add request timestamp to Redis Sorted Set.
     */
    public void addRequestTimestamp(String key, long timestamp) {

        redisTemplate.opsForZSet()
                .add(key, String.valueOf(timestamp), timestamp);
    }

    /**
     * Remove timestamps older than the current window.
     */
    public void removeOldTimestamps(String key, long minTimestamp) {

        redisTemplate.opsForZSet()
                .removeRangeByScore(key, 0, minTimestamp);
    }

    /**
     * Count requests inside the current window.
     */
    public Long getRequestCountInWindow(String key) {

        Long count = redisTemplate.opsForZSet().zCard(key);

        return count == null ? 0L : count;
    }

    /**
     * Set expiry for Sliding Window key.
     */
    public void setSlidingWindowExpiry(String key, long seconds) {

        redisTemplate.expire(key, seconds, TimeUnit.SECONDS);
    }
}