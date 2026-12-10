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