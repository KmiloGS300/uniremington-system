# UniRemington System

## Descripción

UniRemington System es un sistema académico distribuido basado en arquitectura de microservicios desarrollado con Spring Boot y Spring Cloud.

El sistema permite administrar estudiantes, cursos y matrículas, aplicando comunicación entre microservicios mediante REST y OpenFeign.

---

## Arquitectura del Proyecto

El proyecto está compuesto por los siguientes módulos:

### eureka-server (Puerto 8761)

Servidor de descubrimiento de servicios encargado de registrar dinámicamente los microservicios.

### api-gateway (Puerto 8080)

Punto único de acceso al sistema. Centraliza el enrutamiento de las peticiones hacia los microservicios.

### ms-courses (Puerto 8081)

Microservicio encargado de la administración de cursos y control de cupos.

Funciones principales:

* Crear cursos
* Consultar cursos
* Actualizar cursos
* Eliminar cursos
* Reservar cupos
* Liberar cupos

### ms-students (Puerto 8082)

Microservicio encargado de la gestión de estudiantes y matrículas.

Funciones principales:

* Crear estudiantes
* Consultar estudiantes
* Actualizar estudiantes
* Eliminar estudiantes
* Matricular estudiantes en cursos
* Cancelar matrículas

---

## Tecnologías Utilizadas

* Java 21
* Spring Boot 3.5.0
* Spring Cloud 2025.0.0
* Spring Data JPA
* Netflix Eureka
* Spring Cloud Gateway
* OpenFeign
* H2 Database
* Maven
* Lombok
* Swagger / OpenAPI
* JUnit 5
* Mockito
* MockMvc
* JaCoCo

---

## Patrón de Arquitectura

Cada microservicio implementa una arquitectura por capas:

Controller → Service → Repository → Entity

Esto permite mantener una separación clara de responsabilidades y facilita las pruebas unitarias.

---

## Ejecución del Proyecto

### 1. Levantar Eureka Server

Ejecutar:

```bash
mvn spring-boot:run
```

Acceder a:

http://localhost:8761

---

### 2. Levantar API Gateway

Ejecutar:

```bash
mvn spring-boot:run
```

Puerto:

```text
8080
```

---

### 3. Levantar ms-courses

Ejecutar:

```bash
mvn spring-boot:run
```

Puerto:

```text
8081
```

---

### 4. Levantar ms-students

Ejecutar:

```bash
mvn spring-boot:run
```

Puerto:

```text
8082
```

---

## Comunicación entre Microservicios

La comunicación entre microservicios se realiza mediante OpenFeign.

Flujo principal:

1. El estudiante solicita matrícula.
2. ms-students valida que el estudiante exista y esté activo.
3. ms-students invoca a ms-courses mediante Feign Client.
4. ms-courses reserva un cupo.
5. Se registra la matrícula.

---

## Documentación API

Swagger está disponible en:

### ms-courses

```text
http://localhost:8081/swagger-ui.html
```

### ms-students

```text
http://localhost:8082/swagger-ui.html
```

---

## Testing

El proyecto incluye:

* Pruebas Unitarias de Servicios
* Pruebas Unitarias de Controladores
* Mockito
* MockMvc
* JaCoCo

Ejecutar pruebas:

```bash
mvn test
```

Ejecutar validación completa:

```bash
mvn clean verify
```

---

## Cobertura de Código

Cobertura obtenida:

* ms-students: 91%
* ms-courses: 86%

La configuración de JaCoCo impide que el build sea exitoso si la cobertura es inferior al 80%.

---

## Autor

Camilo Galvis Serna

Ingeniería de Sistemas

Corporación Universitaria Remington
