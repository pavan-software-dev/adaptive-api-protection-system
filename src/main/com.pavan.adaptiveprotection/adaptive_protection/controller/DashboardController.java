package adaptive_protection.controller;

import adaptive_protection.dashboard.DashboardService;
import adaptive_protection.dashboard.DashboardState;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @GetMapping("/dashboard")
    public DashboardState getDashboard() {
        return dashboardService.getState();
    }
}