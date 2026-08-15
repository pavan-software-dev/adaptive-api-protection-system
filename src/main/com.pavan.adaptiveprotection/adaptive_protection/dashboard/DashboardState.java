package adaptive_protection.dashboard;

import adaptive_protection.threat.ThreatLevel;

public class DashboardState {

    private String currentAlgorithm;

    private ThreatLevel currentThreatLevel;

    private int threatScore;

    private long totalRequests;

    private long blockedRequests;

    private long allowedRequests;

    private String lastClientIp;


    public String getCurrentAlgorithm() {
        return currentAlgorithm;
    }

    public void setCurrentAlgorithm(String currentAlgorithm) {
        this.currentAlgorithm = currentAlgorithm;
    }


    public ThreatLevel getCurrentThreatLevel() {
        return currentThreatLevel;
    }

    public void setCurrentThreatLevel(ThreatLevel currentThreatLevel) {
        this.currentThreatLevel = currentThreatLevel;
    }


    public int getThreatScore() {
        return threatScore;
    }

    public void setThreatScore(int threatScore) {
        this.threatScore = threatScore;
    }


    public long getTotalRequests() {
        return totalRequests;
    }

    public void setTotalRequests(long totalRequests) {
        this.totalRequests = totalRequests;
    }


    public long getBlockedRequests() {
        return blockedRequests;
    }

    public void setBlockedRequests(long blockedRequests) {
        this.blockedRequests = blockedRequests;
    }


    public long getAllowedRequests() {
        return allowedRequests;
    }

    public void setAllowedRequests(long allowedRequests) {
        this.allowedRequests = allowedRequests;
    }


    public String getLastClientIp() {
        return lastClientIp;
    }

    public void setLastClientIp(String lastClientIp) {
        this.lastClientIp = lastClientIp;
    }

}