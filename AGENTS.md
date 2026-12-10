# AGENTS.md

Instrucciones para el agente de IA que abra este repositorio (Claude Code, Cursor, Codex, Copilot, Gemini). Se cargan solas: no hay que pegar nada en ningun chat.

## Que es este repositorio

Es el codigo base de un reto de aprendizaje de Pragma: **Implementación de Operaciones CRUD en Base de Datos NoSQL**.

| | |
|---|---|
| Tema | Domina las Operaciones CRUD y los Principios de CAP y BASE |
| Nivel | advanced-l2 |
| Chapter | Backend |
| Especialidad | Java |
| Stack | Java / Spring Boot 3.5 |
| Patron arquitectonico | hexagonal/clean con adaptadores para DynamoDB |
| Tiempo estimado | 8 horas |

## Receta del stack

Esqueleto obligatorio:

- `pom.xml en la raiz`
- `clase con @SpringBootApplication`
- `application.yml en src/main/resources`
- `capa de dominio con entidades y puertos`
- `capa de aplicacion con casos de uso`
- `capa de infraestructura con adaptadores y @RestController`

Trampas conocidas:

- TODA `<version>` del pom va con tres segmentos: la del parent (ej. `3.5.6`) y la de cada dependencia que la lleve (ej. Resilience4j `2.2.0`). `3.4` y `2.0` no existen como artefacto y el build muere resolviendo dependencias.
- Las dependencias que el parent POM gestiona van SIN `<version>`: `spring-boot-starter-web`, `-data-jpa`, `-validation`, `-test`, etc.
- Resilience4j publica un artefacto por linea de Spring Boot. Con Spring Boot 3 va `resilience4j-spring-boot3` con version de tres segmentos (ej. `2.2.0`, no `2.0`). `resilience4j-spring-boot2` es de Spring Boot 2 y rompe el arranque.
- Si usas anotaciones de validacion (`@NotNull`, `@Size`, `@Positive`) declara `spring-boot-starter-validation`: el starter web no las trae.
- El `spring-boot-maven-plugin` tiene que estar en `<build><plugins>` o no se empaqueta ejecutable.
- Spring Boot 3 usa `jakarta.*`, nunca `javax.*`.
- Cada archivo empieza con su `package` y con un `import` por cada clase del proyecto que viva en otro paquete. Usar `PaymentService` desde `infrastructure` sin `import com.x.application.PaymentService` no compila.

Dependencias:

- org.springframework.boot:spring-boot-starter-web
- org.springframework.boot:spring-boot-starter-test
- com.amazonaws:aws-java-sdk-dynamodb 1.12.797
- org.mockito:mockito-core
- org.projectlombok:lombok
- org.springframework.boot:spring-boot-starter-actuator
- org.springframework.boot:spring-boot-starter-data-jpa
- org.springframework.boot:spring-boot-starter-validation
- software.amazon.awssdk:dynamodb 2.60.3
- software.amazon.awssdk:dynamodb-enhanced 2.60.3
- software.amazon.awssdk:core 2.60.3

## Tu tarea

Dejar este proyecto en estado **verificable**: que el comando de verificacion corra sin errores. Escribi los archivos en disco, en este repositorio. No generes ZIPs ni archivos adjuntos.

En orden:

1. Corre `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` y mira que falla.
2. Completa lo que falte de la lista de abajo: manifiesto de dependencias, punto de entrada, capa de interfaz y las capas del patron declarado.
3. Arregla SOLO los errores que impiden compilar o arrancar.
4. Volve a correr `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` hasta que pase.
5. Pará ahí.

## Regla dura: las fases son trabajo del humano

**PROHIBIDO implementar los entregables de las fases.** El valor del reto esta en que la persona los resuelva. Tu trabajo es que tenga un proyecto que arranca; el hueco pedagogico se queda como esta.

No resuelvas nada de esto:

- **Fase 1 — Configuración del Entorno y Creación de la Base de Datos**: Entorno de desarrollo configurado y base de datos NoSQL creada con colecciones para productos.
- **Fase 2 — Implementación de Operaciones CRUD**: Operaciones CRUD implementadas y funcionando en la base de datos NoSQL, cumpliendo con los principios del Teorema CAP y el modelo BASE.
- **Fase 3 — Evaluación y Optimización**: Informe técnico que detalle las optimizaciones realizadas y cómo se alinean con CAP y BASE.

Distincion operativa:

- **Arreglar** (si): import faltante, tipo que no existe, dependencia sin declarar, error de sintaxis, archivo referenciado que no existe.
- **No tocar** (no): logica de negocio incompleta, validaciones ausentes, secretos hardcodeados, APIs deprecadas que funcionan, concurrencia insegura, patrones mejorables. Eso es lo que la persona tiene que encontrar.

## Superficie de practica (NO completes)

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs. No toques la logica que el reto pide completar.

- [ ] `src/main/java/infrastructure/adapter/AwsDynamoDBTableProducts.java` — La pieza p1 (Definición de esquemas NoSQL con decisiones CAP/BASE, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/application/service/DatabaseConfigService.java` — La pieza p2 (Configuración inicial de la base de datos con principios CAP/BASE, fase f1) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/application/service/ProductService.java` — La pieza p3 (Implementación de operaciones CRUD con principios CAP/BASE, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/infrastructure/adapter/ProductRepositoryDynamoDB.java` — La pieza p4 (Adaptador de salida para operaciones CRUD con manejo de errores CAP/BASE, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/application/service/CAPBASEOptimizer.java` — La pieza p5 (Evaluación y optimización de operaciones CRUD con principios CAP/BASE, fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Configuración del Entorno y Creación de la Base de Datos | Definición de esquemas NoSQL con decisiones CAP/BASE | `src/main/java/infrastructure/adapter/AwsDynamoDBTableProducts.java:aws_dynamodb_table.products` | El entorno de desarrollo está configurado con MongoDB como base de datos NoSQL.; La colección de productos está creada con índices adecuados para soportar operaciones CRUD eficientes.; La configuración inicial refleja decisiones de CAP (priorizando Disponibilidad y Tolerancia al Particionado) y BASE (Estado Suave y Consistencia Eventual).; Se valida que la base de datos no permite esquemas rígidos y soporta documentos flexibles. | — | — |
| f1 — Configuración del Entorno y Creación de la Base de Datos | Configuración inicial de la base de datos con principios CAP/BASE | `src/main/java/application/service/DatabaseConfigService.java:DatabaseConfigService` | El entorno de desarrollo está configurado con MongoDB como base de datos NoSQL.; La colección de productos está creada con índices adecuados para soportar operaciones CRUD eficientes.; La configuración inicial refleja decisiones de CAP (priorizando Disponibilidad y Tolerancia al Particionado) y BASE (Estado Suave y Consistencia Eventual).; Se valida que la base de datos no permite esquemas rígidos y soporta documentos flexibles. | — | — |
| f2 — Implementación de Operaciones CRUD | Implementación de operaciones CRUD con principios CAP/BASE | `src/main/java/application/service/ProductService.java:ProductService` | Las operaciones CRUD están implementadas y funcionan correctamente.; Las operaciones respetan los principios CAP (priorizando Disponibilidad y Tolerancia al Particionado) y BASE (Básicamente Disponible, Estado Suave, Eventualmente Consistente).; Se manejan casos de error como documentos duplicados, recursos no encontrados y fallos de conexión. | — | — |
| f2 — Implementación de Operaciones CRUD | Adaptador de salida para operaciones CRUD con manejo de errores CAP/BASE | `src/main/java/infrastructure/adapter/ProductRepositoryDynamoDB.java:ProductRepositoryDynamoDB` | Las operaciones CRUD están implementadas y funcionan correctamente.; Las operaciones respetan los principios CAP (priorizando Disponibilidad y Tolerancia al Particionado) y BASE (Básicamente Disponible, Estado Suave, Eventualmente Consistente).; Se manejan casos de error como documentos duplicados, recursos no encontrados y fallos de conexión. | — | — |
| f3 — Evaluación y Optimización | Evaluación y optimización de operaciones CRUD con principios CAP/BASE | `src/main/java/application/service/CAPBASEOptimizer.java:CAPBASEOptimizer` | Se entrega un informe técnico que detalla las optimizaciones realizadas.; El informe demuestra cómo las optimizaciones mantienen los principios CAP y BASE. | — | — |

## Pruebas de aceptacion y ubicacion de la logica

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

La logica de cada pieza va en su archivo; no la muevas a otro.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| Aunque has trabajado con mongoDB es necesario que fortalezcas la definicion del Teorema CAP y el modelo BASE | sin ubicar | Restriccion no verificada en sin ubicar |

## Lo que falta y tenes que completar

No se detectaron huecos: estan los archivos declarados, el boilerplate del stack y ninguna referencia quedo colgando. Igual corre el comando de verificacion — que los archivos existan no garantiza que compilen.

### Presentes (13)

- `pom.xml`
- `src/main/java/domain/model/Product.java`
- `src/main/java/domain/model/CAP_BASE_Principles.java`
- `src/main/java/domain/model/OptimizationReport.java`
- `src/main/java/domain/port/ProductRepository.java`
- `src/main/java/infrastructure/client/DatabaseClient.java`
- `src/main/java/infrastructure/adapter/AwsDynamoDBTableProducts.java`
- `src/main/java/application/service/DatabaseConfigService.java`
- `src/main/java/application/service/ProductService.java`
- `src/main/java/infrastructure/adapter/ProductRepositoryDynamoDB.java`
- `src/main/java/application/service/CAPBASEOptimizer.java`
- `src/main/java/resources/application.yml`
- `src/main/java/Application.java`

### Capas del patron declarado

Son las capas que la propuesta arquitectonica plantea, marcadas segun existan hoy en el repo. Orientan donde poner el codigo nuevo; no son una condicion para compilar.

- `src/main/java/com/inventory/app/domain/model` (ausente)
- `src/main/java/com/inventory/app/domain/port` (ausente)
- `src/main/java/com/inventory/app/application/service` (ausente)
- `src/main/java/com/inventory/app/infrastructure/adapter` (ausente)
- `src/main/java/com/inventory/app/infrastructure/config` (ausente)
- `src/main/java/com/inventory/app/infrastructure/client` (ausente)
- `src/main/resources` (ausente)
- `src/test/java/com/inventory/app` (ausente)

## Verificacion

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

El comando tiene que pasar SIN implementar los archivos de la superficie de practica: solo andamiaje.

Ese comando pasando es la definicion de "terminado" para vos.

## Convenciones que tenes que respetar

- Un solo ecosistema: no declares librerias de otro lenguaje ni mezcles gestores de paquetes.
- Toda libreria que uses tiene que estar declarada en el manifiesto de dependencias.
- Todo import declarado tiene que usarse; todo tipo usado tiene que existir o venir de una dependencia declarada.
- El patron es **hexagonal/clean con adaptadores para DynamoDB**: los contratos (interfaces, puertos) los define la capa interna y los implementa la externa, nunca al revés.
- Los archivos que crees llevan implementacion real, no stubs: sin `TODO`, sin cuerpos vacios, sin `// getters y setters`.

## Contexto del candidato

Sirve para calibrar el nivel del codigo, no para resolver las fases.

- Perfil: Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2
- Brecha que el reto ataca: Realiza operaciones básicas en bases de datos NoSQL, como crear, obtener, actualizar y eliminar (CRUD). Aplica las características principales de las bases de datos NoSQL, e identifica el Teorema CAP (Consistencia, Disponibilidad y Tolerancia al Particionado) y el modelo BASE (Básicamente Disponible, Estado Suave, Eventualmente Consistente).

---

*Generado por Challenge Generator — Pragma. `README.md` tiene el enunciado completo del reto para la persona. `PROMPT_MEJORA.md` es la variante para pegar en un chat, si se prefiere ese flujo.*
