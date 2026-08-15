package adaptive_protection.controller;

import adaptive_protection.monitor.AlgorithmHistory;
import adaptive_protection.monitor.AlgorithmHistoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AlgorithmHistoryController {

    private final AlgorithmHistoryService algorithmHistoryService;

    public AlgorithmHistoryController(
            AlgorithmHistoryService algorithmHistoryService) {

        this.algorithmHistoryService = algorithmHistoryService;
    }

    @GetMapping("/algorithm-history")
    public List<AlgorithmHistory> getHistory() {

        return algorithmHistoryService.getHistory();
    }
}