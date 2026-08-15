package adaptive_protection.threat;

public class ThreatResult {

    private ThreatLevel threatLevel;
    private String reason;

    public ThreatResult() {
    }

    public ThreatResult(ThreatLevel threatLevel, String reason) {
        this.threatLevel = threatLevel;
        this.reason = reason;
    }

    public ThreatLevel getThreatLevel() {
        return threatLevel;
    }

    public void setThreatLevel(ThreatLevel threatLevel) {
        this.threatLevel = threatLevel;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    @Override
    public String toString() {
        return "ThreatResult{" +
                "threatLevel=" + threatLevel +
                ", reason='" + reason + '\'' +
                '}';
    }
}