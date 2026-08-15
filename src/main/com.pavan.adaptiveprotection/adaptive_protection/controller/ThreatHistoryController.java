package adaptive_protection.controller;

import adaptive_protection.monitor.ThreatHistory;
import adaptive_protection.monitor.ThreatHistoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ThreatHistoryController {

    private final ThreatHistoryService threatHistoryService;

    public ThreatHistoryController(
            ThreatHistoryService threatHistoryService) {

        this.threatHistoryService = threatHistoryService;
    }

    @GetMapping("/threat-history")
    public List<ThreatHistory> getHistory() {

        return threatHistoryService.getHistory();
    }
}