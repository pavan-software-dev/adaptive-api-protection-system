package adaptive_protection.adaptive;

import adaptive_protection.threat.ThreatLevel;
import org.springframework.stereotype.Service;

@Service
public class AdaptiveDecisionService {

    public String chooseAlgorithm(ThreatLevel threatLevel) {

        switch (threatLevel) {

            case LOW:
                return "FIXED_WINDOW";

            case MEDIUM:
                return "SLIDING_WINDOW";

            case HIGH:
                return "TOKEN_BUCKET";

            default:
                return "FIXED_WINDOW";
        }
    }
}