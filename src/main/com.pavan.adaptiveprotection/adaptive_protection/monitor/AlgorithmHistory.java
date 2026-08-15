package adaptive_protection.monitor;

import java.time.LocalDateTime;

public class AlgorithmHistory {

    private LocalDateTime timestamp;

    private String algorithm;

    public AlgorithmHistory() {
    }

    public AlgorithmHistory(LocalDateTime timestamp,
                            String algorithm) {
        this.timestamp = timestamp;
        this.algorithm = algorithm;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public void setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
    }
}