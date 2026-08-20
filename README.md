# Ruta Opita - Spring Boot

Aplicación web para la gestión de lugares turísticos y usuarios del proyecto Ruta Opita.

## Evidencia

GA7-220501096-AA3-EV02 - Módulos de software codificados y probados.

## Tecnologías utilizadas

- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Thymeleaf
- Hibernate
- MySQL
- Maven
- HTML
- CSS
- Git y GitHub
- Eclipse IDE

## Arquitectura del proyecto

El proyecto utiliza una arquitectura por capas:

- Controller: recibe las solicitudes del usuario.
- Service: contiene la lógica de negocio.
- Repository: realiza el acceso a datos mediante Spring Data JPA.
- Model: contiene las entidades del sistema.
- Templates: contiene las interfaces desarrolladas con Thymeleaf.

## Gestión de lugares

- Listar lugares turísticos.
- Registrar nuevos lugares.
- Editar lugares.
- Eliminar lugares.
- Validar campos obligatorios.
- Validar longitud de los datos ingresados.

## Gestión de usuarios

- Listar usuarios.
- Registrar usuarios.
- Editar usuarios.
- Eliminar usuarios.
- Validar nombre de usuario.
- Validar longitud mínima de la clave.

## Base de datos

La aplicación utiliza MySQL con la base de datos:

ruta_opita

La contraseña de conexión se configura mediante la variable de entorno DB_PASSWORD y no se almacena directamente en el repositorio.

## Pruebas realizadas

Se realizaron pruebas de creación, consulta, modificación, eliminación y validación de datos, comprobando el funcionamiento del CRUD del sistema.

## Repositorio

https://github.com/enduromonje-sys/rutaopita-springboot

## Proyecto

Ruta Opita - Aplicación Web con Spring Boot