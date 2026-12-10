// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application.service;

import domain.model.CAP_BASE_Principles;
import domain.model.Product;
import domain.port.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final CAP_BASE_Principles capBasePrinciples;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
        this.capBasePrinciples = CAP_BASE_Principles.forDynamoDB();
    }

    public CompletableFuture<Product> create(Product product) {
      throw new UnsupportedOperationException("TODO(reto): create");
    }

    public CompletableFuture<Product> get(String productId) {
      throw new UnsupportedOperationException("TODO(reto): get");
    }

    public CompletableFuture<Product> update(Product product) {
      throw new UnsupportedOperationException("TODO(reto): update");
    }

    public CompletableFuture<Void> delete(String productId) {
      throw new UnsupportedOperationException("TODO(reto): delete");
    }

    private <T> T retryOnEventualConsistency(ThrowingSupplier<CompletableFuture<T>> operation) {
      throw new UnsupportedOperationException("TODO(reto): retryOnEventualConsistency");
    }

    @FunctionalInterface
    private interface ThrowingSupplier<T> {
        T get() throws Exception;
    }
}

class ConditionalCheckFailedException extends RuntimeException {
    public ConditionalCheckFailedException(String message) {
        super(message);
    }
}