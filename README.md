# Cascaron SpringBoot BigQuery CloudRun 

Este proyecto es un ejemplo experimental de como transformar un backend sencillo para:
- Usar **Spring Boot 3** y **Java 17**
- Consultar datos desde **BigQuery** (en lugar de una base de datos relacional tradicional)
- Seguir una arquitectura mas "empresarial": **Controlador-Servicio-Repositorio**
- Empaquetar la aplicacion en Docker
- Dejarla lista para desplegar en **Cloud Run**

La idea es que este ejemplo sirva como **ejemplo/experimento/cascaron** para migrar otros microservicios, por ejemplo, de Oracle/WebLogic hacia Google Cloud Platform.