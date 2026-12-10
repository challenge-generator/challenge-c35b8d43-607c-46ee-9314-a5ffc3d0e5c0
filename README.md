# Implementación de Operaciones CRUD en Base de Datos NoSQL

El sistema de gestión de inventario de una tienda de electrónica requiere la implementación de operaciones CRUD en una base de datos NoSQL. El inventario incluye productos con atributos como nombre, precio, stock y categoría. El sistema debe cumplir con los principios del Teorema CAP y el modelo BASE. Fortalece tu comprensión del Teorema CAP y el modelo BASE mientras implementas las operaciones.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Domina las Operaciones CRUD y los Principios de CAP y BASE |
| **Nivel** | advanced-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 8 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** Java 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y verificar que compila y arranca antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y compila ejecutando `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Confirma que el comando termina sin errores: el proyecto arranca y sus pruebas corren.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** El proyecto compila/arranca sin errores con `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Configuración del Entorno y Creación de la Base de Datos

**Objetivo:** Configurar el entorno de desarrollo y crear la estructura básica de la base de datos NoSQL.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Configura el entorno de desarrollo para trabajar con una base de datos NoSQL.
- Crea la estructura básica de la base de datos, incluyendo colecciones para productos.

**Entregable:** Entorno de desarrollo configurado y base de datos NoSQL creada con colecciones para productos.

<details>
<summary>Pistas de conocimiento</summary>

- Recuerda las características principales de las bases de datos NoSQL.
- Identifica las ventajas de usar una base de datos NoSQL para este caso de uso.

</details>

### Fase 2: Implementación de Operaciones CRUD

**Objetivo:** Implementar las operaciones CRUD (Crear, Leer, Actualizar, Eliminar) en la base de datos NoSQL.

**Tiempo estimado:** 4 horas

**Instrucciones:**

- Implementa las operaciones CRUD para gestionar productos en la base de datos NoSQL.
- Asegúrate de que las operaciones cumplan con los principios del Teorema CAP y el modelo BASE.

**Entregable:** Operaciones CRUD implementadas y funcionando en la base de datos NoSQL, cumpliendo con los principios del Teorema CAP y el modelo BASE.

<details>
<summary>Pistas de conocimiento</summary>

- Revisa la definición del Teorema CAP y el modelo BASE antes de implementar las operaciones.
- Considera cómo aplicar estos principios en tu implementación.

</details>

### Fase 3: Evaluación y Optimización

**Objetivo:** Evaluar y optimizar las operaciones CRUD implementadas.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Analizar el rendimiento de las operaciones CRUD bajo condiciones de particionamiento de red (simulando fallos).
- Documentar cómo se priorizó Disponibilidad sobre Consistencia en escenarios de fallo (CAP).
- Explicar cómo se garantiza la Consistencia Eventual (BASE) mediante mecanismos como reintentos o colas de mensajes.
- Validar que las optimizaciones (ej: índices, queries optimizados) no comprometen los principios CAP/BASE.

**Entregable:** Informe técnico que detalle las optimizaciones realizadas y cómo se alinean con CAP y BASE.

<details>
<summary>Pistas de conocimiento</summary>

- Considera métricas como tiempo de respuesta y utilización de recursos para evaluar el rendimiento.
- Piensa en estrategias de optimización que mantengan la consistencia, disponibilidad y tolerancia al particionamiento.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué son las operaciones CRUD y cómo se aplican en una base de datos NoSQL?
- **paraQueSirve**: ¿Para qué sirven los principios del Teorema CAP y el modelo BASE en el diseño de sistemas distribuidos?
- **comoSeUsa**: ¿Cómo se implementan las operaciones CRUD en una base de datos NoSQL cumpliendo con los principios del Teorema CAP y el modelo BASE?
- **erroresComunes**: ¿Cuáles son los errores comunes al implementar operaciones CRUD en una base de datos NoSQL y cómo se pueden evitar?
- **queDecisionesImplica**: ¿Qué decisiones implica la implementación de operaciones CRUD en una base de datos NoSQL para cumplir con los principios del Teorema CAP y el modelo BASE?

## Criterios de Evaluacion

- Configuración correcta del entorno de desarrollo y creación de la base de datos NoSQL.
- Implementación correcta de las operaciones CRUD en la base de datos NoSQL.
- Cumplimiento de los principios del Teorema CAP y el modelo BASE en la implementación de las operaciones CRUD.
- Evaluación y optimización efectiva de las operaciones CRUD.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Configuración del Entorno y Creación de la Base de Datos | Definición de esquemas NoSQL con decisiones CAP/BASE | `src/main/java/infrastructure/adapter/AwsDynamoDBTableProducts.java:aws_dynamodb_table.products` | El entorno de desarrollo está configurado con MongoDB como base de datos NoSQL.; La colección de productos está creada con índices adecuados para soportar operaciones CRUD eficientes.; La configuración inicial refleja decisiones de CAP (priorizando Disponibilidad y Tolerancia al Particionado) y BASE (Estado Suave y Consistencia Eventual).; Se valida que la base de datos no permite esquemas rígidos y soporta documentos flexibles. | — | — |
| f1 — Configuración del Entorno y Creación de la Base de Datos | Configuración inicial de la base de datos con principios CAP/BASE | `src/main/java/application/service/DatabaseConfigService.java:DatabaseConfigService` | El entorno de desarrollo está configurado con MongoDB como base de datos NoSQL.; La colección de productos está creada con índices adecuados para soportar operaciones CRUD eficientes.; La configuración inicial refleja decisiones de CAP (priorizando Disponibilidad y Tolerancia al Particionado) y BASE (Estado Suave y Consistencia Eventual).; Se valida que la base de datos no permite esquemas rígidos y soporta documentos flexibles. | — | — |
| f2 — Implementación de Operaciones CRUD | Implementación de operaciones CRUD con principios CAP/BASE | `src/main/java/application/service/ProductService.java:ProductService` | Las operaciones CRUD están implementadas y funcionan correctamente.; Las operaciones respetan los principios CAP (priorizando Disponibilidad y Tolerancia al Particionado) y BASE (Básicamente Disponible, Estado Suave, Eventualmente Consistente).; Se manejan casos de error como documentos duplicados, recursos no encontrados y fallos de conexión. | — | — |
| f2 — Implementación de Operaciones CRUD | Adaptador de salida para operaciones CRUD con manejo de errores CAP/BASE | `src/main/java/infrastructure/adapter/ProductRepositoryDynamoDB.java:ProductRepositoryDynamoDB` | Las operaciones CRUD están implementadas y funcionan correctamente.; Las operaciones respetan los principios CAP (priorizando Disponibilidad y Tolerancia al Particionado) y BASE (Básicamente Disponible, Estado Suave, Eventualmente Consistente).; Se manejan casos de error como documentos duplicados, recursos no encontrados y fallos de conexión. | — | — |
| f3 — Evaluación y Optimización | Evaluación y optimización de operaciones CRUD con principios CAP/BASE | `src/main/java/application/service/CAPBASEOptimizer.java:CAPBASEOptimizer` | Se entrega un informe técnico que detalla las optimizaciones realizadas.; El informe demuestra cómo las optimizaciones mantienen los principios CAP y BASE. | — | — |

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| Aunque has trabajado con mongoDB es necesario que fortalezcas la definicion del Teorema CAP y el modelo BASE | sin ubicar | Restriccion no verificada en sin ubicar |

## Verificacion

El proyecto esta listo para trabajar cuando este comando corre sin errores:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
