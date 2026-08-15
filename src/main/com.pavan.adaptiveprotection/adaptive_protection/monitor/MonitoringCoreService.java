package adaptive_protection.monitor;

import adaptive_protection.dashboard.DashboardService;
import adaptive_protection.event.EventService;
import adaptive_protection.event.EventType;
import adaptive_protection.metrics.MetricsService;
import adaptive_protection.stream.DashboardStreamService;
import adaptive_protection.threat.ThreatLevel;
import org.springframework.stereotype.Service;

@Service
public class MonitoringCoreService {

    private final DashboardService dashboardService;
    private final MetricsService metricsService;
    private final EventService eventService;
    private final AlgorithmHistoryService algorithmHistoryService;
    private final ThreatHistoryService threatHistoryService;
    private final DashboardStreamService dashboardStreamService;

    public MonitoringCoreService(
            DashboardService dashboardService,
            MetricsService metricsService,
            EventService eventService,
            AlgorithmHistoryService algorithmHistoryService,
            ThreatHistoryService threatHistoryService,
            DashboardStreamService dashboardStreamService) {

        this.dashboardService = dashboardService;
        this.metricsService = metricsService;
        this.eventService = eventService;
        this.algorithmHistoryService = algorithmHistoryService;
        this.threatHistoryService = threatHistoryService;
        this.dashboardStreamService = dashboardStreamService;
    }

    public void recordRequest(String method,
                              String uri,
                              String ip) {

        dashboardService.incrementTotalRequests();
        dashboardService.setLastClientIp(ip);

        metricsService.incrementTotalRequests();
        metricsService.registerClient(ip);

        eventService.addEvent(
                EventType.REQUEST,
                method + " " + uri + " from " + ip
        );

        dashboardStreamService.broadcast(
                dashboardService.getState()
        );
    }

    public void recordThreat(ThreatLevel threatLevel) {

        dashboardService.updateThreat(threatLevel);

        threatHistoryService.record(threatLevel);

        eventService.addEvent(
                EventType.THREAT,
                "Threat Level : " + threatLevel
        );

        dashboardStreamService.broadcast(
                dashboardService.getState()
        );
    }

    public void recordAlgorithm(String algorithm) {

        dashboardService.updateAlgorithm(algorithm);

        algorithmHistoryService.record(algorithm);

        eventService.addEvent(
                EventType.ALGORITHM,
                "Using " + algorithm
        );

        dashboardStreamService.broadcast(
                dashboardService.getState()
        );
    }

    public void recordAllowed(String ip) {

        dashboardService.incrementAllowedRequests();
        metricsService.incrementAllowedRequests();

        eventService.addEvent(
                EventType.ALLOWED,
                "Allowed IP : " + ip
        );

        dashboardStreamService.broadcast(
                dashboardService.getState()
        );
    }

    public void recordBlocked(String ip) {

        dashboardService.incrementBlockedRequests();
        metricsService.incrementBlockedRequests();

        eventService.addEvent(
                EventType.BLOCKED,
                "Blocked IP : " + ip
        );

        dashboardStreamService.broadcast(
                dashboardService.getState()
        );
    }

    public void recordResponseTime(long executionTime) {

        metricsService.recordResponseTime(executionTime);

        dashboardStreamService.broadcast(
                metricsService.getState()
        );
    }
}