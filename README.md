# LearningPlatformValidation

Proyecto desarrollado para la Evaluación Final Transversal de la asignatura **Desarrollo Backend I**.

El sistema corresponde a una API REST desarrollada con **Java 17**, **Spring Boot**, **Spring Web MVC**, **Spring Data JPA**, **Oracle Cloud**, **Oracle Wallet**, **H2 para pruebas**, **Actuator**, **AOP** y validaciones mediante DTO.

## Requisitos

- Java 17
- Maven Wrapper incluido en el proyecto
- Oracle Cloud Autonomous Database
- Oracle Wallet descargado y descomprimido
- Visual Studio Code o IDE compatible
- Postman para pruebas de endpoints

## Configuración de variables de entorno

El proyecto utiliza variables de entorno para evitar dejar credenciales reales escritas directamente en el archivo `application.properties`.

Antes de ejecutar la aplicación, se deben configurar las siguientes variables:

- `DB_USERNAME`: usuario de conexión a Oracle Cloud.
- `DB_PASSWORD`: contraseña de conexión a Oracle Cloud.
- `ORACLE_WALLET_PATH`: ruta local donde se encuentra descomprimido el Wallet de Oracle.

## Ejemplo en PowerShell

```powershell
$env:DB_USERNAME="ADMIN"
$env:DB_PASSWORD="TU_PASSWORD_DE_ORACLE"
$env:ORACLE_WALLET_PATH="C:\ruta\a\tu\wallet"
```

## Ejemplo en WSL / Linux

```bash
export DB_USERNAME="ADMIN"
export DB_PASSWORD="TU_PASSWORD_DE_ORACLE"
export ORACLE_WALLET_PATH="/home/usuario/wallets/Wallet_LearningPlatform"
```

## Ejecución del proyecto

Desde la raíz del proyecto, ejecutar:

```bash
bash ./mvnw spring-boot:run
```

En Windows también se puede ejecutar con:

```powershell
.\mvnw.cmd spring-boot:run
```

Por defecto, la aplicación queda disponible en:

```text
http://localhost:8080
```

## Ejecución de pruebas

El proyecto incluye un perfil de pruebas con H2 en memoria, por lo que las pruebas automáticas no dependen de Oracle Cloud ni del Wallet.

Para ejecutar las pruebas:

```bash
bash ./mvnw test
```

## Base de datos

La base de datos principal corresponde a **Oracle Cloud Autonomous Database**, utilizando conexión mediante **Oracle Wallet**.

La conexión se configura en:

```text
src/main/resources/application.properties
```

El perfil de pruebas se configura en:

```text
src/main/resources/application-test.properties
```

La persistencia se realiza mediante **Spring Data JPA** e **Hibernate**, utilizando repositorios que extienden de `JpaRepository`.

## Endpoints principales

### Autenticación

```text
POST /api/auth/registro
POST /api/auth/login
POST /api/auth/recuperar-contrasena
```

### Usuarios

```text
GET    /api/usuarios
GET    /api/usuarios/{id}
POST   /api/usuarios
PUT    /api/usuarios/{id}
DELETE /api/usuarios/{id}
```

### Cursos

```text
GET    /api/cursos
GET    /api/cursos/{id}
POST   /api/cursos
PUT    /api/cursos/{id}
DELETE /api/cursos/{id}
```

### Inscripciones

```text
GET    /api/inscripciones/curso/{cursoId}
POST   /api/inscripciones
DELETE /api/inscripciones/{id}
```

### Evaluaciones

```text
GET    /api/evaluaciones
GET    /api/evaluaciones/{id}
GET    /api/evaluaciones/curso/{cursoId}
POST   /api/evaluaciones
PUT    /api/evaluaciones/{id}
DELETE /api/evaluaciones/{id}
```

### Actuator

```text
GET /actuator/health
```

## Autenticación

La autenticación implementada corresponde a una validación simple de usuario y contraseña contra la base de datos.

No se utiliza JWT, Spring Security, filtros, interceptores ni headers obligatorios

## Estructura general del proyecto

```text
src/main/java/com/duoc/LearningPlatformValidation
├── aspect
├── controller
├── dto
│   ├── request
│   └── response
├── exception
├── model
├── repository
└── service
```

## Pruebas con Postman

Las pruebas funcionales se realizan mediante Postman, validando operaciones de creación, consulta, actualización, eliminación, autenticación simple y manejo de errores.

Para las solicitudes que requieren envío de datos, se utiliza:

```text
Body → raw → JSON
```

## Observación

Para repetir pruebas de creación de usuarios, se recomienda utilizar correos nuevos o limpiar previamente los datos de prueba, debido a que el campo `correo` es único en la base de datos.