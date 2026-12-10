package domain.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.util.Objects;

public record Product(
    @NotBlank(message = "Product ID cannot be blank")
    String productId,

    @NotBlank(message = "Product name cannot be blank")
    String name,

    @NotBlank(message = "Category cannot be blank")
    String category,

    @NotNull(message = "Price cannot be null")
    @PositiveOrZero(message = "Price must be positive or zero")
    Double price,

    @NotNull(message = "Stock cannot be null")
    @PositiveOrZero(message = "Stock must be positive or zero")
    Integer stock,

    @NotBlank(message = "Supplier cannot be blank")
    String supplier
) {
    public Product {
        Objects.requireNonNull(productId, "Product ID cannot be null");
        Objects.requireNonNull(name, "Product name cannot be null");
        Objects.requireNonNull(category, "Category cannot be null");
        Objects.requireNonNull(price, "Price cannot be null");
        Objects.requireNonNull(stock, "Stock cannot be null");
        Objects.requireNonNull(supplier, "Supplier cannot be null");
    }

    public Product withStock(int newStock) {
        return new Product(productId, name, category, price, newStock, supplier);
    }

    public Product withPrice(double newPrice) {
        return new Product(productId, name, category, newPrice, stock, supplier);
    }
}