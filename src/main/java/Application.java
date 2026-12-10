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