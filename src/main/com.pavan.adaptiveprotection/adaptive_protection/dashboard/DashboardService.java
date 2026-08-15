package adaptive_protection.dashboard;

import adaptive_protection.threat.ThreatLevel;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final DashboardState state = new DashboardState();


    public DashboardState getState() {
        return state;
    }


    public void updateAlgorithm(String algorithm) {

        state.setCurrentAlgorithm(algorithm);

    }


    public void updateThreat(ThreatLevel threatLevel) {

        state.setCurrentThreatLevel(threatLevel);

        int score;

        switch (threatLevel) {

            case LOW:
                score = 20;
                break;

            case MEDIUM:
                score = 50;
                break;

            case HIGH:
                score = 85;
                break;

            default:
                score = 0;
        }

        state.setThreatScore(score);
    }


    public void incrementTotalRequests() {

        state.setTotalRequests(
                state.getTotalRequests() + 1
        );

    }


    public void incrementAllowedRequests() {

        state.setAllowedRequests(
                state.getAllowedRequests() + 1
        );

    }


    public void incrementBlockedRequests() {

        state.setBlockedRequests(
                state.getBlockedRequests() + 1
        );

    }


    public void setLastClientIp(String ip) {

        state.setLastClientIp(ip);

    }

}