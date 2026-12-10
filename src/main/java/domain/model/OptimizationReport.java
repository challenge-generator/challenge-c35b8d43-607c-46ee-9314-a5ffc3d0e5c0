package domain.model;

import java.time.Instant;
import java.util.List;
import java.util.Objects;

public record OptimizationReport(
    String reportId,
    Instant generatedAt,
    List<OptimizationSuggestion> suggestions,
    CAP_BASE_Principles capBasePrinciples,
    double performanceScore
) {
    public record OptimizationSuggestion(
        String suggestionId,
        String description,
        OptimizationType type,
        double estimatedImpact
    ) {
        public enum OptimizationType {
            READ_OPTIMIZATION,
            WRITE_OPTIMIZATION,
            CONSISTENCY_TUNING,
            AVAILABILITY_IMPROVEMENT,
            PARTITION_HANDLING
        }
    }

    public OptimizationReport {
        Objects.requireNonNull(reportId, "Report ID cannot be null");
        Objects.requireNonNull(generatedAt, "Generated at timestamp cannot be null");
        Objects.requireNonNull(suggestions, "Suggestions list cannot be null");
        Objects.requireNonNull(capBasePrinciples, "CAP-BASE principles cannot be null");
        if (performanceScore < 0 || performanceScore > 1) {
            throw new IllegalArgumentException("Performance score must be between 0 and 1");
        }
    }

    public boolean hasCriticalSuggestions() {
        return suggestions.stream()
            .anyMatch(s -> s.estimatedImpact > 0.7);
    }

    public String getSummary() {
        return String.format(
            "Optimization Report %s generated at %s with %d suggestions. Performance score: %.2f. %s",
            reportId,
            generatedAt,
            suggestions.size(),
            performanceScore,
            capBasePrinciples.getBaseComplianceDescription()
        );
    }
}