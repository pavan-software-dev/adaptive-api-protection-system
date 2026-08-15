package adaptive_protection.monitor;

import adaptive_protection.threat.ThreatLevel;

import java.time.LocalDateTime;

public class ThreatHistory {

    private LocalDateTime timestamp;

    private ThreatLevel threatLevel;

    public ThreatHistory() {
    }

    public ThreatHistory(LocalDateTime timestamp,
                         ThreatLevel threatLevel) {

        this.timestamp = timestamp;
        this.threatLevel = threatLevel;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public ThreatLevel getThreatLevel() {
        return threatLevel;
    }

    public void setThreatLevel(ThreatLevel threatLevel) {
        this.threatLevel = threatLevel;
    }
}