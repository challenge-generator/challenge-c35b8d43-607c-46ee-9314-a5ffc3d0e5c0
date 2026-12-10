// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application.service;

import domain.model.CAP_BASE_Principles;
import infrastructure.client.DatabaseClient;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Service
public class DatabaseConfigService {
    private final DatabaseClient databaseClient;
    private final CAP_BASE_Principles capBasePrinciples;

    public DatabaseConfigService(DatabaseClient databaseClient) {
        this.databaseClient = databaseClient;
        this.capBasePrinciples = CAP_BASE_Principles.forDynamoDB();
    }

    public void configureInitialSettings() {
      throw new UnsupportedOperationException("TODO(reto): configureInitialSettings");
    }

    private void configureReplicasAndRetries() {
      throw new UnsupportedOperationException("TODO(reto): configureReplicasAndRetries");
    }

    private void enableEventualConsistency() {
      throw new UnsupportedOperationException("TODO(reto): enableEventualConsistency");
    }

    private void validateNoSQLSchemaFlexibility() {
      throw new UnsupportedOperationException("TODO(reto): validateNoSQLSchemaFlexibility");
    }

    public CAP_BASE_Principles getCurrentConfiguration() {
        return capBasePrinciples;
    }
}