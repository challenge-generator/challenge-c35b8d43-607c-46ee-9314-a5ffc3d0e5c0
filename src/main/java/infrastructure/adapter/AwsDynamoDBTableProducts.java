// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.adapter;

import software.amazon.awssdk.services.dynamodb.model.*;
import java.util.List;

public class AwsDynamoDBTableProducts {
    public static final String TABLE_NAME = "products";
    public static final String PARTITION_KEY = "productId";
    public static final String GSI_NAME = "category-index";
    public static final String GSI_PARTITION_KEY = "category";

    public CreateTableRequest createTableRequest() {
      throw new UnsupportedOperationException("TODO(reto): createTableRequest");
    }

    public void validateTableSchemaFlexibility() {
      throw new UnsupportedOperationException("TODO(reto): validateTableSchemaFlexibility");
    }
}