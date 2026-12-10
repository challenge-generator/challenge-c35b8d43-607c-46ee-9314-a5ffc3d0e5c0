# Prompt para Mejorar el Codigo Base

Copia y pega el contenido del bloque de abajo en un asistente de IA (Claude, ChatGPT)
para obtener el proyecto completo y arrancable. Guarda los archivos que te devuelva en la
carpeta del repo, respetando exactamente las rutas.

Si preferis trabajar en tu editor con un agente local (Claude Code, Cursor, Copilot), usa `AGENTS.md` en vez de este archivo: dice lo mismo pero para que escriba los archivos en disco.

## Las dos reglas que no se negocian

1. **Completa el boilerplate.** Todo lo que el proyecto necesita para compilar y arrancar: manifiesto de dependencias, punto de entrada, configuracion, capa de interfaz, y las capas del patron arquitectonico declarado. Eso es andamiaje y es tu trabajo.
2. **NO resuelvas el reto.** Los entregables de las fases son el trabajo de la persona. El hueco pedagogico se deja como esta: el proyecto arranca, pero lo que el reto pide implementar NO esta implementado.

Dicho de otra forma: si algo impide compilar, arreglalo. Si algo es logica de negocio incompleta, validaciones ausentes, un secreto hardcodeado o un patron mejorable, dejalo exactamente como esta — es lo que la persona tiene que encontrar.

## Superficie de practica — NO resuelvas

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs.

- `src/main/java/infrastructure/adapter/AwsDynamoDBTableProducts.java` — La pieza p1 (Definición de esquemas NoSQL con decisiones CAP/BASE, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/application/service/DatabaseConfigService.java` — La pieza p2 (Configuración inicial de la base de datos con principios CAP/BASE, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/application/service/ProductService.java` — La pieza p3 (Implementación de operaciones CRUD con principios CAP/BASE, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/infrastructure/adapter/ProductRepositoryDynamoDB.java` — La pieza p4 (Adaptador de salida para operaciones CRUD con manejo de errores CAP/BASE, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/application/service/CAPBASEOptimizer.java` — La pieza p5 (Evaluación y optimización de operaciones CRUD con principios CAP/BASE, fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2

### Brecha de conocimiento
Realiza operaciones básicas en bases de datos NoSQL, como crear, obtener, actualizar y eliminar (CRUD). Aplica las características principales de las bases de datos NoSQL, e identifica el Teorema CAP (Consistencia, Disponibilidad y Tolerancia al Particionado) y el modelo BASE (Básicamente Disponible, Estado Suave, Eventualmente Consistente).

### Reto
- Tema: Domina las Operaciones CRUD y los Principios de CAP y BASE
- Seniority: advanced-l2
- Tipo: practical
- Título: Implementación de Operaciones CRUD en Base de Datos NoSQL
- Tiempo estimado: 8 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 1: Configuración del Entorno y Creación de la Base de Datos — objetivo: Configurar el entorno de desarrollo y crear la estructura básica de la base de datos NoSQL. — entregable (NO resolver): Entorno de desarrollo configurado y base de datos NoSQL creada con colecciones para productos.
- Fase 2: Implementación de Operaciones CRUD — objetivo: Implementar las operaciones CRUD (Crear, Leer, Actualizar, Eliminar) en la base de datos NoSQL. — entregable (NO resolver): Operaciones CRUD implementadas y funcionando en la base de datos NoSQL, cumpliendo con los principios del Teorema CAP y el modelo BASE.
- Fase 3: Evaluación y Optimización — objetivo: Evaluar y optimizar las operaciones CRUD implementadas. — entregable (NO resolver): Informe técnico que detalle las optimizaciones realizadas y cómo se alinean con CAP y BASE.

Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 0 — ¿Esto es un proyecto o una carcasa?
Antes de extraer archivos, leé el Briefing (si está) y diagnosticá el adjunto.

Es CARCASA si ocurre CUALQUIERA de estas:
- No hay manifiesto de dependencias del stack del briefing (manifest.json de VTEX IO / package.json / pom.xml / build.gradle / requirements.txt / go.mod / *.tf / *.csproj, según corresponda)
- Hay un "binario" que en realidad es un comentario ("no puede ser mostrado como texto plano", placeholder .fig/.docx vacío)
- Los markdowns ya completan entregables de fases posteriores ("se implementó fade-in", lista de áreas ya resuelta)

Si es CARCASA:
- MATERIALIZÁ un proyecto que arranca en el stack del briefing (VTEX IO Store Framework, Angular, Terraform, pytest, Nest, etc.). Incluí manifiesto, punto de entrada y capa de interfaz reales.
- NO copies los markdowns de "solución" como si fueran el producto. Son ruido de generación.
- NO resuelvas las fases del briefing (están marcadas PROHIBIDO). Dejá el hueco pedagógico: el flujo existe, las microinteracciones/calidad/infra que el reto pide NO están hechas.
- Después seguí al PASO 5 (entrega de archivos).

Si es un proyecto REAL (manifiesto + código que compila o arranca):
- Seguí PASO 1 en adelante. 🔴 compilación sí. 🟡 pedagógico no.

PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Entrega de archivos
Entregá cada archivo con su ruta completa, respetando exactamente la estructura de rutas
indicada por los marcadores: un bloque por archivo, precedido por su ruta. No generes ZIPs
ni archivos adjuntos.
La entrega debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: Entregá los archivos completos al finalizar. No preguntes si el usuario
quiere recibirlos. Simplemente entregalos; No debes desplegar en el chat el resumen de lo que arreglaste, solo entregá los archivos.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación, placeholders o binarios fake, NO la reproduzcas:
aplicá PASO 0 (materializar el proyecto del briefing). Reproducir la carcasa es un fallo.
No agregues texto después del último archivo entregado
No preguntes si el usuario quiere los archivos: simplemente entregalos siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:

// === ARCHIVO: pom.xml ===
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.13</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>reto</artifactId>
    <version>1.0.0</version>
    <name>reto</name>

    <properties>
        <java.version>21</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>com.amazonaws</groupId>
            <artifactId>aws-java-sdk-dynamodb</artifactId>
            <version>1.12.797</version>
        </dependency>
        <dependency>
            <groupId>org.mockito</groupId>
            <artifactId>mockito-core</artifactId>
        </dependency>
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-actuator</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>
        <dependency>
            <groupId>software.amazon.awssdk</groupId>
            <artifactId>dynamodb</artifactId>
            <version>2.60.3</version>
        </dependency>
        <dependency>
            <groupId>software.amazon.awssdk</groupId>
            <artifactId>dynamodb-enhanced</artifactId>
            <version>2.60.3</version>
        </dependency>
        <dependency>
            <groupId>software.amazon.awssdk</groupId>
            <artifactId>core</artifactId>
            <version>2.60.3</version>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

// === ARCHIVO: src/main/java/domain/model/Product.java ===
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

// === ARCHIVO: src/main/java/domain/model/CAP_BASE_Principles.java ===
package domain.model;

import java.util.Objects;

/**
 * Represents the CAP theorem and BASE principles configuration for distributed database systems.
 *
 * <h2>Teorema CAP</h2>
 * <p>El teorema CAP establece que un sistema distribuido solo puede garantizar dos de las tres propiedades simultaneamente:</p>
 * <ul>
 *   <li><strong>Consistency (Consistencia)</strong>: Todos los nodos ven los mismos datos al mismo tiempo.</li>
 *   <li><strong>Availability (Disponibilidad)</strong>: Cada peticion recibe una respuesta, sin garantia de que sea la mas reciente.</li>
 *   <li><strong>Partition Tolerance (Tolerancia a Particiones)</strong>: El sistema continua operando apesar de fallos de red entre nodos.</li>
 * </ul>
 *
 * <h2>Modelo BASE</h2>
 * <p>BASE es un modelo alternativo a ACID para sistemas distribuidos, especialmente en NoSQL:</p>
 * <ul>
 *   <li><strong>Basically Available (Básicamente Disponible)</strong>: El sistema garantiza la disponibilidad de los datos.</li>
 *   <li><strong>Soft State (Estado Suave)</strong>: El estado del sistema puede cambiar con el tiempo, incluso sin entrada.</li>
 *   <li><strong>Eventual Consistency (Consistencia Eventual)</strong>: El sistema eventualmente alcanzara consistencia si no recibe nuevas entradas.</li>
 * </ul>
 *
 * <p>Este modelo es comun en sistemas como MongoDB, DynamoDB y otros databases NoSQL que priorizan disponibilidad y tolerancia a particiones.</p>
 */
public record CAP_BASE_Principles(
    ConsistencyLevel consistency,
    AvailabilityLevel availability,
    PartitionToleranceLevel partitionTolerance,
    boolean isBaseCompliant
) {
    public enum ConsistencyLevel {
        STRONG, EVENTUAL, NONE
    }

    public enum AvailabilityLevel {
        HIGH, MEDIUM, LOW
    }

    public enum PartitionToleranceLevel {
        HIGH, MEDIUM, LOW
    }

    public CAP_BASE_Principles {
        Objects.requireNonNull(consistency, "Consistency level cannot be null");
        Objects.requireNonNull(availability, "Availability level cannot be null");
        Objects.requireNonNull(partitionTolerance, "Partition tolerance level cannot be null");
    }

    public static CAP_BASE_Principles forDynamoDB() {
        return new CAP_BASE_Principles(
            ConsistencyLevel.EVENTUAL,
            AvailabilityLevel.HIGH,
            PartitionToleranceLevel.HIGH,
            true
        );
    }

    public String getCapTradeoffDescription() {
        return switch (consistency) {
            case STRONG -> "Prioritizes consistency over availability during partitions";
            case EVENTUAL -> "Balances consistency and availability with eventual consistency";
            case NONE -> "No consistency guarantees during partitions";
        };
    }

    public String getBaseComplianceDescription() {
        return isBaseCompliant
            ? "Complies with BASE principles: Basically Available, Soft state, Eventual consistency"
            : "Does not comply with BASE principles";
    }
}

// === ARCHIVO: src/main/java/domain/model/OptimizationReport.java ===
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

// === ARCHIVO: src/main/java/domain/port/ProductRepository.java ===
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

// === ARCHIVO: src/main/java/infrastructure/client/DatabaseClient.java ===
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

// === ARCHIVO: src/main/java/infrastructure/adapter/AwsDynamoDBTableProducts.java ===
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

// === ARCHIVO: src/main/java/application/service/DatabaseConfigService.java ===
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

// === ARCHIVO: src/main/java/application/service/ProductService.java ===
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

// === ARCHIVO: src/main/java/infrastructure/adapter/ProductRepositoryDynamoDB.java ===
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

// === ARCHIVO: src/main/java/application/service/CAPBASEOptimizer.java ===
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

// === ARCHIVO: src/main/java/resources/application.yml ===
spring:
  application:
    name: reto-inventario
  profiles:
    active: ${SPRING_PROFILES_ACTIVE:default}
  main:
    web-application-type: servlet
    allow-bean-definition-overriding: false

server:
  port: ${SERVER_PORT:8080}
  servlet:
    context-path: /api
    encoding:
      charset: UTF-8
      enabled: true
      force: true

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics,prometheus
      base-path: /actuator
  endpoint:
    health:
      show-details: always
      show-components: always
  health:
    livenessState:
      enabled: true
    readinessState:
      enabled: true
  metrics:
    export:
      prometheus:
        enabled: true

aws:
  dynamodb:
    endpoint: ${AWS_DYNAMODB_ENDPOINT:http://localhost:8000}
    region: ${AWS_REGION:us-east-1}
    table:
      products:
        name: products
        partition-key: productId
        sort-key: null
        gsi:
          - name: category-index
            partition-key: category
            sort-key: null
          - name: supplier-index
            partition-key: supplier
            sort-key: null
    config:
      max-retries: 3
      retry-delay-ms: 100
      connection-timeout-ms: 5000
      socket-timeout-ms: 10000
      max-connections: 50
      consistent-reads: false
      billing-mode: PAY_PER_REQUEST

cap-base:
  consistency-level: EVENTUAL
  availability-level: HIGH
  partition-tolerance-level: HIGH
  is-base-compliant: true
  retry:
    max-attempts: 3
    initial-interval-ms: 100
    multiplier: 2.0
    max-interval-ms: 5000
  circuit-breaker:
    enabled: true
    failure-threshold: 50
    wait-duration-in-open-state-ms: 30000
    permitted-number-of-calls-in-half-open-state: 3
  rate-limiter:
    enabled: true
    limit-for-period: 100
    limit-refresh-period-ms: 1000

logging:
  level:
    root: INFO
    com.example.reto: DEBUG
    com.amazonaws: WARN
    software.amazon.awssdk: WARN
    org.springframework.web: INFO
    org.springframework.boot: INFO
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"
    file: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"
  file:
    name: logs/application.log
    max-size: 10MB
    max-history: 30

retry:
  async:
    core-pool-size: 10
    max-pool-size: 50
    queue-capacity: 100
    thread-name-prefix: retry-

error:
  handling:
    include-stacktrace: ${ERROR_INCLUDE_STACKTRACE:never}
    include-message: always
    include-binding-errors: always

dynamodb:
  local:
    enabled: ${DYNAMODB_LOCAL_ENABLED:false}
  schema:
    auto-create: true
    validate-on-startup: true

product:
  validation:
    max-name-length: 200
    max-category-length: 100
    max-supplier-length: 150
    min-price: 0.0
    min-stock: 0
  defaults:
    low-stock-threshold: 10
    default-category: "uncategorized"
    default-supplier: "unknown"

// === ARCHIVO: src/main/java/Application.java ===
package com.example.reto;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;

@SpringBootApplication
@ComponentScan(
    basePackages = {"com.example.reto", "application", "domain", "infrastructure"},
    excludeFilters = @ComponentScan.Filter(
        type = FilterType.REGEX,
        pattern = ".*Test.*"
    )
)
public class Application {

    private static final Logger logger = LoggerFactory.getLogger(Application.class);

    public static void main(String[] args) {
        logger.info("Iniciando aplicación de gestión de inventario con principios CAP/BASE");
        SpringApplication.run(Application.class, args);
        logger.info("Aplicación iniciada correctamente");
    }

    @Bean
    public CommandLineRunner startupRunner() {
        return args -> {
            logger.info("========================================");
            logger.info("Sistema de Gestión de Inventario");
            logger.info("Implementación con principios CAP/BASE");
            logger.info("========================================");
            logger.info("El sistema está configurado para:");
            logger.info("- Alta disponibilidad (Availability: HIGH)");
            logger.info("- Tolerancia al particionado (Partition Tolerance: HIGH)");
            logger.info("- Consistencia eventual (Consistency: EVENTUAL)");
            logger.info("- Cumplimiento BASE: Basically Available, Soft state, Eventual consistency");
            logger.info("========================================");
            logger.info("Endpoints disponibles:");
            logger.info("- /api/products - CRUD de productos");
            logger.info("- /actuator/health - Health check");
            logger.info("========================================");
        };
    }
}
```
