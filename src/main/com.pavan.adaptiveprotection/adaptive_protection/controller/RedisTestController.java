package adaptive_protection.controller;

import adaptive_protection.service.RedisCounterService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RedisTestController {

    private final RedisCounterService redisCounterService;

    public RedisTestController(RedisCounterService redisCounterService) {
        this.redisCounterService = redisCounterService;
    }

    @GetMapping("/redis/test")
    public String testRedis() {

        String key = "test-counter";

        Long count = redisCounterService.incrementRequestCount(key);

        // Set expiry only the first time
        if (count == 1) {
            redisCounterService.setExpiry(key, 60);
        }

        return "Redis Counter = " + count;
    }
}