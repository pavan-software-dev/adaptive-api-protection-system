package adaptive_protection.controller;

import adaptive_protection.stream.DashboardStreamService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
public class StreamController {

    private final DashboardStreamService dashboardStreamService;

    public StreamController(
            DashboardStreamService dashboardStreamService) {

        this.dashboardStreamService = dashboardStreamService;
    }

    @GetMapping("/stream")
    public SseEmitter stream() {

        return dashboardStreamService.connect();
    }
}