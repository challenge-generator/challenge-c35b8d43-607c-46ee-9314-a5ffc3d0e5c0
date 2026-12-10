package infrastructure.client;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

public interface DatabaseClient {
    CompletableFuture<Void> putItem(String tableName, String key, Map<String, Object> item);
    CompletableFuture<Map<String, Object>> getItem(String tableName, String key);
    CompletableFuture<Void> updateItem(String tableName, String key, Map<String, Object> updateValues);
    CompletableFuture<Void> deleteItem(String tableName, String key);
    CompletableFuture<List<Map<String, Object>>> scanTable(String tableName);

    <T> CompletableFuture<List<T>> queryByIndex(
        String tableName,
        String indexName,
        String keyCondition,
        Map<String, Object> expressionValues,
        Class<T> resultClass
    );
}