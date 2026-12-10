// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application.service;

import domain.model.CAP_BASE_Principles;
import domain.model.OptimizationReport;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

public class CAPBASEOptimizer {

    private final ProductService productService;

    public CAPBASEOptimizer(ProductService productService) {
        this.productService = Objects.requireNonNull(productService, "ProductService cannot be null");
    }

    public OptimizationReport evaluateAndOptimize() {
      throw new UnsupportedOperationException("TODO(reto): evaluateAndOptimize");
    }

    private CAP_BASE_Principles evaluateCAPCompliance() {
      throw new UnsupportedOperationException("TODO(reto): evaluateCAPCompliance");
    }

    private void evaluateReadOperations(List<OptimizationReport.OptimizationSuggestion> suggestions) {
      throw new UnsupportedOperationException("TODO(reto): evaluateReadOperations");
    }

    private void evaluateWriteOperations(List<OptimizationReport.OptimizationSuggestion> suggestions) {
      throw new UnsupportedOperationException("TODO(reto): evaluateWriteOperations");
    }

    private void evaluateConsistencyTuning(List<OptimizationReport.OptimizationSuggestion> suggestions) {
      throw new UnsupportedOperationException("TODO(reto): evaluateConsistencyTuning");
    }

    private void evaluateAvailabilityImprovements(List<OptimizationReport.OptimizationSuggestion> suggestions) {
      throw new UnsupportedOperationException("TODO(reto): evaluateAvailabilityImprovements");
    }

    private void evaluatePartitionHandling(List<OptimizationReport.OptimizationSuggestion> suggestions) {
      throw new UnsupportedOperationException("TODO(reto): evaluatePartitionHandling");
    }

    private double calculatePerformanceScore(List<OptimizationReport.OptimizationSuggestion> suggestions) {
      throw new UnsupportedOperationException("TODO(reto): calculatePerformanceScore");
    }

    public static class EvaluationException extends RuntimeException {
        public EvaluationException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}