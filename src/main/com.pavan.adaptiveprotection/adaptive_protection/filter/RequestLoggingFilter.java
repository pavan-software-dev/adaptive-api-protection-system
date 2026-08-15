package com.pavan.adaptiveprotection.adaptive_protection.filter;

import adaptive_protection.adaptive.AlgorithmSelector;
import adaptive_protection.limiter.RateLimiter;
import adaptive_protection.model.RateLimitResult;
import adaptive_protection.monitor.MonitoringCoreService;
import adaptive_protection.monitor.TrafficMonitorService;
import adaptive_protection.threat.ThreatDetectionService;
import adaptive_protection.threat.ThreatResult;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    private static final Logger logger =
            LoggerFactory.getLogger(RequestLoggingFilter.class);

    private final AlgorithmSelector algorithmSelector;
    private final ThreatDetectionService threatDetectionService;
    private final TrafficMonitorService trafficMonitorService;
    private final MonitoringCoreService monitoringCoreService;

    public RequestLoggingFilter(
            AlgorithmSelector algorithmSelector,
            ThreatDetectionService threatDetectionService,
            TrafficMonitorService trafficMonitorService,
            MonitoringCoreService monitoringCoreService) {

        this.algorithmSelector = algorithmSelector;
        this.threatDetectionService = threatDetectionService;
        this.trafficMonitorService = trafficMonitorService;
        this.monitoringCoreService = monitoringCoreService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        long startTime = System.currentTimeMillis();

        String method = request.getMethod();
        String uri = request.getRequestURI();
        String ip = request.getRemoteAddr();

        logger.info("========== Incoming Request ==========");
        logger.info("Method : {}", method);
        logger.info("URI    : {}", uri);
        logger.info("IP     : {}", ip);

        monitoringCoreService.recordRequest(method, uri, ip);

        long requestCount = trafficMonitorService.increment(ip);

        ThreatResult threatResult =
                threatDetectionService.detectThreat(ip, requestCount);

        monitoringCoreService.recordThreat(
                threatResult.getThreatLevel()
        );

        RateLimiter rateLimiter =
                algorithmSelector.getRateLimiter(
                        threatResult.getThreatLevel()
                );

        monitoringCoreService.recordAlgorithm(
                rateLimiter.getClass().getSimpleName()
        );

        RateLimitResult result = rateLimiter.isAllowed(ip);

        if (!result.isAllowed()) {

            monitoringCoreService.recordBlocked(ip);

            response.setStatus(429);
            response.setContentType("text/plain");
            response.getWriter().write("Too Many Requests");

            return;
        }

        monitoringCoreService.recordAllowed(ip);

        filterChain.doFilter(request, response);

        long executionTime =
                System.currentTimeMillis() - startTime;

        monitoringCoreService.recordResponseTime(
                executionTime
        );

        logger.info("Response Status : {}", response.getStatus());
        logger.info("Execution Time  : {} ms", executionTime);
        logger.info("======================================");
    }
}