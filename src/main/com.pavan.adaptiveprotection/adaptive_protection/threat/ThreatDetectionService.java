package adaptive_protection.threat;

import org.springframework.stereotype.Service;

@Service
public class ThreatDetectionService {

    public ThreatResult detectThreat(String clientId, long requestCount) {

        if (requestCount >= 20) {

            return new ThreatResult(
                    ThreatLevel.HIGH,
                    "Very high request volume detected"
            );
        }

        if (requestCount >= 10) {

            return new ThreatResult(
                    ThreatLevel.MEDIUM,
                    "Moderate request volume detected"
            );
        }

        return new ThreatResult(
                ThreatLevel.LOW,
                "Normal traffic"
        );
    }
}