# Sistema de Depreciación de Activos

Aplicación web para administrar activos y apoyar el cálculo y seguimiento de su depreciación. Incluye módulos para activos, departamentos, tipos de activo, tipos de depreciación, periodos, cálculos, historial y usuarios.

## Tecnologías

- Java 17
- Spring Boot
- Spring MVC y Thymeleaf
- Spring Security
- Spring Data JPA / Hibernate
- MySQL
- Maven

## Requisitos

- JDK 17
- MySQL
- Maven (opcional: el proyecto incluye Maven Wrapper)

## Base de datos

El proyecto está configurado para conectarse a una base de datos MySQL llamada `depreciacion_db`.

Antes de ejecutar la aplicación:

1. Crea la base de datos y prepara su esquema.
2. Configura la URL, el usuario y la contraseña en `depreciacion_activos/src/main/resources/application.properties`.
3. Revisa el archivo `bd_depreciacion_activos.sql` de esta carpeta. Verifica y ejecuta las instrucciones que correspondan a tu instalación.

Hibernate está configurado con `ddl-auto=validate`, así que espera que las tablas ya existan y coincidan con las entidades.

No guardes contraseñas reales en archivos versionados. Usa variables de entorno o configuración local para las credenciales.

## Ejecutar la aplicación

Desde la carpeta del proyecto Spring Boot:

```bash
cd depreciacion_activos
