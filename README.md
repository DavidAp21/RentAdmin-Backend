
# RentAdmin — Backend

Sistema web de gestión de alquileres comerciales.

## Información académica

- Institución: Cibertec
- Curso: Desarrollo de Aplicaciones Web I
- Docente: Miguel Ángel Berrio Huamani
- Alumno: David Leonardo Aponte Huaytan
- Grupo: 11
- Año: 2026

## Descripción del proyecto

RentAdmin es una solución informática desarrollada para optimizar
la administración de locales comerciales de un negocio familiar.

El sistema permite centralizar la información de los inmuebles,
inquilinos, contratos de alquiler y mensualidades, facilitando
el seguimiento de ingresos, obligaciones pendientes y disponibilidad
de los establecimientos comerciales.

## Funcionalidades principales

- Autenticación segura mediante JWT.
- Protección de contraseñas mediante BCrypt.
- Gestión de locales comerciales.
- Gestión de inquilinos.
- Gestión de contratos de alquiler.
- Gestión de pagos y mensualidades.
- Control automático del estado de ocupación de locales.
- Identificación de pagos pendientes, pagados y vencidos.
- Dashboard con indicadores financieros y operativos.
- Validación de datos y manejo de excepciones.
- Persistencia de información en MySQL.

## Tecnologías utilizadas

- Java 27
- Spring Boot 4.2
- Spring MVC
- Spring Security
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Lombok
- Jakarta Validation
- OAuth2 Resource Server
- JWT
- BCrypt
- JUnit
- Mockito
- JaCoCo
- H2 Database
- Postman
- IntelliJ IDEA
- Git y GitHub

## Arquitectura del proyecto

El backend está desarrollado siguiendo una arquitectura por capas,
aplicando separación de responsabilidades e inyección de dependencias
mediante constructores.

src/main/java/com/rentadmin/

    config       - Configuración y seguridad
    controller   - Controladores REST
    dto          - Transferencia y validación de datos
    entity       - Entidades de persistencia
    enums        - Estados y roles
    exception    - Manejo global de excepciones
    repository   - Acceso a datos
    security     - Autenticación de usuarios
    service      - Lógica y reglas de negocio

## Requisitos de instalación

- JDK 27
- MySQL Server
- IntelliJ IDEA o un editor compatible con Java
- Git
- PowerShell para los comandos de ejecución en Windows

El proyecto incluye Maven Wrapper, por lo que no es necesario
instalar Maven de forma independiente.

## Instalación y configuración

### 1. Clonar el repositorio

```bash
git clone https://github.com/DavidAp21/RentAdmin-Backend.git
cd RentAdmin-Backend
```

### 2. Crear la base de datos

Ejecutar en MySQL Workbench:

```sql
CREATE DATABASE IF NOT EXISTS rentadmin
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
```

Las tablas serán generadas automáticamente mediante Hibernate
al iniciar la aplicación.

### 3. Configurar las variables de entorno

Abrir PowerShell desde la carpeta principal del backend.

Configurar la contraseña del servidor MySQL local:

```powershell
$env:MYSQL_PASSWORD = Read-Host "Contraseña MySQL" -MaskInput
```

Definir una contraseña para el administrador del aplicativo:

```powershell
$env:ADMIN_PASSWORD = Read-Host "Contraseña RentAdmin" -MaskInput
```

Generar una clave secreta JWT:

```powershell
$bytes = New-Object byte[] 32
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$rng.GetBytes($bytes)
$env:JWT_SECRET = [Convert]::ToBase64String($bytes)
```

Las credenciales deben configurarse localmente y no deben
publicarse en el repositorio.

### 4. Ejecutar el backend

Desde la misma terminal:

```powershell
.\mvnw.cmd spring-boot:run
```

El servidor estará disponible en:

http://localhost:8080

## Credenciales de acceso

Usuario inicial: admin

Contraseña: definida mediante la variable de entorno ADMIN_PASSWORD.

El usuario administrador se genera automáticamente durante la
primera ejecución si todavía no existe en la base de datos.

La contraseña se almacena de manera cifrada mediante hash BCrypt.
Si el administrador ya existe, modificar ADMIN_PASSWORD no cambia
su contraseña registrada.

## Servicios REST

| Método | Endpoint | Descripción |
|---|---|---|
| POST | /api/auth/login | Autenticación |
| GET | /api/dashboard | Indicadores generales |
| GET | /api/locales | Listar locales |
| GET | /api/locales/{id} | Consultar local |
| POST | /api/locales | Registrar local |
| PUT | /api/locales/{id} | Actualizar local |
| DELETE | /api/locales/{id} | Eliminar local |
| GET | /api/inquilinos | Listar inquilinos |
| GET | /api/inquilinos/{id} | Consultar inquilino |
| POST | /api/inquilinos | Registrar inquilino |
| PUT | /api/inquilinos/{id} | Actualizar inquilino |
| DELETE | /api/inquilinos/{id} | Eliminar inquilino |
| GET | /api/contratos | Listar contratos |
| GET | /api/contratos/{id} | Consultar contrato |
| POST | /api/contratos | Registrar contrato |
| PUT | /api/contratos/{id} | Actualizar contrato |
| DELETE | /api/contratos/{id} | Eliminar contrato |
| GET | /api/pagos | Listar pagos |
| GET | /api/pagos/{id} | Consultar pago |
| POST | /api/pagos | Registrar pago |
| PUT | /api/pagos/{id} | Actualizar pago |
| DELETE | /api/pagos/{id} | Eliminar pago |

Los servicios administrativos requieren autenticación mediante
un token JWT enviado en la cabecera Authorization.

```text
Authorization: Bearer TOKEN_JWT
```

## Reglas de negocio

- Impedir el alquiler de locales que no estén disponibles.
- Evitar la duplicidad de códigos y documentos de identidad.
- Validar las fechas y los montos de los contratos.
- Actualizar automáticamente la ocupación de los locales.
- Impedir la duplicidad de mensualidades.
- Determinar el estado de los pagos según su vencimiento.
- Proteger la integridad de los registros relacionados.

## Pruebas de software

Durante el desarrollo se realizaron pruebas funcionales mediante
Postman, pruebas unitarias con Mockito y pruebas de persistencia
mediante Spring Data JPA y H2.

Resultados obtenidos:

| Indicador | Resultado |
|---|---:|
| Endpoints REST definidos | 22 |
| Comprobaciones Postman | 100 |
| Comprobaciones aprobadas | 100 |
| Comprobaciones fallidas | 0 |
| Cobertura de instrucciones | 22 % |
| Cobertura de ramas | 11 % |

### Ejecutar las pruebas automatizadas

```powershell
.\mvnw.cmd clean test
```

### Consultar el reporte de cobertura

```powershell
Start-Process .\target\site\jacoco\index.html
```

## Integración con el frontend

El backend se integra con una aplicación web desarrollada
en Angular, que proporciona interfaces administrativas,
gráficos financieros, formularios y generación de documentos PDF.

Repositorio del frontend:

https://github.com/DavidAp21/RentAdmin-Frontend

Puerto del backend: 8080

Puerto del frontend: 4200

## Autor

David Leonardo Aponte Huaytan

Cibertec — Grupo 11

Proyecto aplicativo 2026.
