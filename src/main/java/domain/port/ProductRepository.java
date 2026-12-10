package domain.port;

import domain.model.Product;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public interface ProductRepository {
    CompletableFuture<Product> save(Product product);
    CompletableFuture<Optional<Product>> findById(String productId);
    CompletableFuture<List<Product>> findAll();
    CompletableFuture<Product> update(Product product);
    CompletableFuture<Void> delete(String productId);

    CompletableFuture<List<Product>> findByCategory(String category);
    CompletableFuture<List<Product>> findLowStockProducts(int threshold);
}