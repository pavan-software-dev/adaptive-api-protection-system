package adaptive_protection.controller;

import adaptive_protection.metrics.MetricsService;
import adaptive_protection.metrics.MetricsState;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MetricsController {

    private final MetricsService metricsService;

    public MetricsController(MetricsService metricsService) {
        this.metricsService = metricsService;
    }

    @GetMapping("/metrics")
    public MetricsState getMetrics() {
        return metricsService.getState();
    }
}