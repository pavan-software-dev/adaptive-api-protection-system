package adaptive_protection.service;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisTokenBucketService {

    private final RedisTemplate<String, Object> redisTemplate;

    public RedisTokenBucketService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    /**
     * Store current token count.
     */
    public void saveTokens(String key, double tokens) {

        redisTemplate.opsForValue().set(key, tokens);
    }

    /**
     * Read current token count.
     */
    public double getTokens(String key) {

        Object value = redisTemplate.opsForValue().get(key);

        if (value == null) {
            return -1;
        }

        return Double.parseDouble(value.toString());
    }

    /**
     * Store last refill timestamp.
     */
    public void saveLastRefillTime(String key, long timestamp) {

        redisTemplate.opsForValue().set(key, timestamp);
    }

    /**
     * Read last refill timestamp.
     */
    public long getLastRefillTime(String key) {

        Object value = redisTemplate.opsForValue().get(key);

        if (value == null) {
            return -1;
        }

        return Long.parseLong(value.toString());
    }

    /**
     * Set expiry.
     */
    public void setExpiry(String key, long seconds) {

        redisTemplate.expire(key, seconds, TimeUnit.SECONDS);
    }
}