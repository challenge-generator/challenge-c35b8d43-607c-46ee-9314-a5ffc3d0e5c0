// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.adapter;

import domain.model.Product;
import domain.port.ProductRepository;
import infrastructure.client.DatabaseClient;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.dynamodb.model.ConditionalCheckFailedException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

@Component
public class ProductRepositoryDynamoDB implements ProductRepository {
    private static final String TABLE_NAME = "products";
    private final DatabaseClient databaseClient;
    private final Executor retryExecutor;

    public ProductRepositoryDynamoDB(DatabaseClient databaseClient) {
        this.databaseClient = databaseClient;
        this.retryExecutor = Executors.newCachedThreadPool();
    }

    @Override
    public CompletableFuture<Product> save(Product product) {
      throw new UnsupportedOperationException("TODO(reto): save");
    }

    @Override
    public CompletableFuture<Optional<Product>> findById(String productId) {
      throw new UnsupportedOperationException("TODO(reto): findById");
    }

    @Override
    public CompletableFuture<List<Product>> findAll() {
      throw new UnsupportedOperationException("TODO(reto): findAll");
    }

    @Override
    public CompletableFuture<Product> update(Product product) {
      throw new UnsupportedOperationException("TODO(reto): update");
    }

    @Override
    public CompletableFuture<Void> delete(String productId) {
      throw new UnsupportedOperationException("TODO(reto): delete");
    }

    @Override
    public CompletableFuture<List<Product>> findByCategory(String category) {
      throw new UnsupportedOperationException("TODO(reto): findByCategory");
    }

    @Override
    public CompletableFuture<List<Product>> findLowStockProducts(int threshold) {
      throw new UnsupportedOperationException("TODO(reto): findLowStockProducts");
    }

    private Map<String, Object> productToMap(Product product) {
      throw new UnsupportedOperationException("TODO(reto): productToMap");
    }

    private Product mapToProduct(Map<String, Object> item) {
      throw new UnsupportedOperationException("TODO(reto): mapToProduct");
    }
}