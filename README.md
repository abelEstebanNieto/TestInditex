# Prices Service

Servicio de consulta de precios para productos de las cadenas del grupo Inditex. Dado un producto, una cadena y una fecha, devuelve el precio que aplica en ese momento según las tarifas configuradas y su prioridad.

## Requisitos previos

- Java 21+
- Maven 3.8+ (o usar el wrapper incluido `mvnw`)

## Tecnologías

- **Spring Boot 3.2.5** — framework base para levantar el servicio REST y gestionar la inyección de dependencias.
- **Spring Data JPA** — acceso a datos mediante repositorios, abstrayendo el SQL y la gestión de conexiones.
- **H2** — base de datos relacional en memoria. Se inicializa con `schema.sql` y `data.sql` al arrancar, sin necesidad de infraestructura externa.
- **JUnit 5 + Mockito** — tests unitarios (dominio aislado con mocks) y tests de integración (endpoint completo con MockMvc).
- **JaCoCo** — genera reportes de cobertura de código tras la ejecución de tests.
- **Maven Wrapper** — permite compilar y ejecutar el proyecto sin necesidad de instalar Maven en la máquina.

## Estructura del proyecto

Arquitectura hexagonal (Ports & Adapters). El dominio no depende de Spring ni JPA — solo Java puro. Los adaptadores de entrada (REST) y salida (JPA/H2) implementan los puertos que define el dominio.

```
com.inditex.prices
├── domain
│   ├── model              → Price (record inmutable)
│   ├── exception          → PriceNotFoundException
│   ├── port/in            → FindPriceUseCase (caso de uso)
│   ├── port/out           → PriceRepositoryPort (contrato de persistencia)
│   └── service            → PriceService (lógica de dominio)
└── infrastructure
    ├── adapter/in/rest    → PriceController, PriceResponse, ExceptionHandler
    ├── adapter/out/persistence → PriceEntity, JpaPriceRepository, Adapter, Mapper
    └── config             → BeanConfiguration (wiring dominio ↔ infra)
```

## Cómo compilar y ejecutar

```bash
./mvnw clean package
./mvnw spring-boot:run
```

En Windows sin Git Bash:

```cmd
mvnw.cmd clean package
mvnw.cmd spring-boot:run
```

## API REST

### GET /api/prices

Consulta el precio aplicable para un producto en una fecha y cadena concretas.

**Parámetros de entrada (query params):**

| Parámetro | Tipo | Formato | Ejemplo |
|---|---|---|---|
| `applicationDate` | LocalDateTime | ISO 8601 | `2020-06-14T10:00:00` |
| `productId` | Long | numérico | `35455` |
| `brandId` | Long | numérico | `1` |

**Respuesta (200 OK):**

```json
{
    "productId": 35455,
    "brandId": 1,
    "priceList": 1,
    "startDate": "2020-06-14T00:00:00",
    "endDate": "2020-12-31T23:59:59",
    "price": 35.50,
    "currency": "EUR"
}
```

**Errores:**
- `400 Bad Request` — falta algún parámetro obligatorio.
- `404 Not Found` — no existe precio aplicable para los datos proporcionados.

**Ejemplo (curl):**

```bash
curl "http://localhost:8080/api/prices?applicationDate=2020-06-14T10:00:00&productId=35455&brandId=1"
```

## Base de datos

H2 en memoria. La tabla y los datos se crean desde `schema.sql` y `data.sql` al arrancar. La desambiguación por prioridad se resuelve directamente en una query nativa con `ORDER BY PRIORITY DESC LIMIT 1`, devolviendo un único registro sin procesamiento adicional en la aplicación.

## Tests

```bash
./mvnw test
```

El reporte de cobertura JaCoCo se genera en `target/site/jacoco/index.html`.

### Tests unitarios

- **PriceServiceTest** — verifica con Mockito que el servicio de dominio delega al repositorio y que devuelve vacío cuando no hay resultados.
- **PriceMapperTest** — comprueba el mapeo entidad JPA → modelo de dominio para todos los campos.

### Tests de integración del repositorio

- **PriceRepositoryAdapterIntegrationTest** — valida la query nativa contra H2: selección por prioridad, producto inexistente, campos correctos en el resultado.

### Tests de integración del endpoint

Los 5 tests del enunciado, ejecutados contra el endpoint REST con MockMvc y la base de datos H2:

| Test | Fecha | Tarifa esperada | Precio esperado |
|---|---|---|---|
| 1 | 14/06 10:00 | 1 | 35.50 EUR |
| 2 | 14/06 16:00 | 2 | 25.45 EUR |
| 3 | 14/06 21:00 | 1 | 35.50 EUR |
| 4 | 15/06 10:00 | 3 | 30.50 EUR |
| 5 | 16/06 21:00 | 4 | 38.95 EUR |

Tests adicionales: parámetros faltantes (400), producto/brand inexistente (404), bordes exactos de los rangos de tarifa, último instante del rango, y validación de moneda en la respuesta.

## Configuración

| Fichero | Ubicación | Descripción |
|---|---|---|
| `application.yml` | `src/main/resources` | Configuración principal: datasource H2, JPA, puerto |
| `application-test.yml` | `src/test/resources` | Perfil de test: activa show-sql y consola H2 |
| `schema.sql` | `src/main/resources` | DDL de la tabla PRICES e índice compuesto |
| `data.sql` | `src/main/resources` | Datos iniciales del enunciado |
