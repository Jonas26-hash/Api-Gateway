# API Gateway con Spring Cloud

Proyecto de arquitectura de microservicios implementado con Spring Cloud Gateway como punto de entrada unificado.

## Descripción

Este proyecto implementa un API Gateway centralizado que enruta solicitudes a dos microservicios independientes, demostrando el patrón de arquitectura de microservicios.

## Estructura del Proyecto

```
Api-Gateway/
├── ms-curso/           # Microservicio de Cursos (puerto 8081)
├── ms-matricula/       # Microservicio de Matrículas (puerto 8082)
└── gateway-service/    # API Gateway (puerto 8080)
```

## Arquitectura

```
        Cliente
           │
           ▼
    ┌─────────────┐
    │   Gateway   │  :8080
    │ (Spring     │
    │  Cloud)     │
    └─────────────┘
      │         │
      ▼         ▼
┌─────────┐  ┌────────────┐
│ ms-     │  │ ms-        │
│ curso   │  │ matricula  │
│ :8081   │  │ :8082      │
└─────────┘  └────────────┘
```

## Endpoints

### Acceso Directo a Microservicios

| Servicio | Puerto | Endpoint |
|----------|--------|----------|
| ms-curso | 8081 | `http://localhost:8081/cursos` |
| ms-matricula | 8082 | `http://localhost:8082/matriculas` |

### Acceso a través del Gateway

| Ruta Gateway | Microservicio destino |
|--------------|----------------------|
| `http://localhost:8080/api/cursos` | ms-curso (8081) |
| `http://localhost:8080/api/matriculas` | ms-matricula (8082) |

## Configuración

### Gateway (application.yml)

```yaml
server:
  port: 8080

spring:
  cloud:
    gateway:
      server:
        webflux:
          routes:
            - id: ms-curso
              uri: http://localhost:8081
              predicates:
                - Path=/api/cursos/**
              filters:
                - StripPrefix=1
            - id: ms-matricula
              uri: http://localhost:8082
              predicates:
                - Path=/api/matriculas/**
              filters:
                - StripPrefix=1
          default-filters:
            - AddRequestHeader=Usuario, Aaron
```

### Filtros Configurados

- **StripPrefix=1**: Elimina el prefijo `/api` antes de enviar la petición al microservicio
- **AddRequestHeader**: Agrega header `Usuario: Aaron` a todas las peticiones

## Tecnologías

- **Java**: JDK 21
- **Spring Boot**: 3.5.13
- **Spring Cloud**: 2025.0.2
- **Maven**: 3.9+
- **IDE**: IntelliJ IDEA

## Ejecución

1. **Ejecutar ms-matricula**:
   ```bash
   MsMatriculaApplication
   ```

2. **Ejecutar ms-curso**:
   ```bash
   MsCursoApplication
   ```

3. **Ejecutar gateway-service**:
   ```bash
   GatewayServiceApplication
   ```

4. **Probar endpoints**:
   - `http://localhost:8080/api/cursos`
   - `http://localhost:8080/api/matriculas`

## Dependencias

### ms-curso / ms-matricula
- Spring Web

### gateway-service
- Spring Cloud Gateway Server Webflux

## Respuestas de Reflexión

### 1. ¿Qué problema resuelve el Gateway?
El API Gateway centraliza el acceso a múltiples microservicios, evitando que el cliente conozca las URLs internas de cada servicio. Actúa como puerta de entrada única.

### 2. ¿Qué ventajas tiene?
- **Seguridad unificada**: Control de acceso centralizado
- **Logging centralizado**: Trazabilidad de todas las peticiones
- **Balanceo de carga**: Distribución de solicitudes
- **Transformación de requests/responses**: Modificación dinámica
- **Desacoplamiento**: El cliente no necesita conocer los servicios internos

### 3. ¿Diferencia Gateway vs Discovery?
- **Gateway**: Punto de entrada que enruta requests (implementación actual)
- **Discovery** (Eureka): Registra y descubre microservicios automáticamente para escalabilidad dinámica

## Autores

- Proyecto desarrollado como parte de la Guía Autónoma - Sesión 04

## Licencia

Este proyecto es de uso educativo.