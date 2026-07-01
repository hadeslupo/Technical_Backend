# API Spring Boot

Este proyecto es una aplicación desarrollada en Java 17 con Spring Boot y Gradle. Funciona como un intermediario (wrapper) que consume e interactúa con la API pública de PetStore (`https://petstore.swagger.io/v2`), añadiendo lógica adicional como el registro de logs y la generación de identificadores de transacción.

## Requisitos previos

- **Java 17** instalado en tu sistema.
- Acceso a Internet (para descargar dependencias de Gradle y consumir la API externa).

## Compilación y Ejecución

El proyecto incluye el wrapper de Gradle (`gradlew`), por lo que no es necesario instalar Gradle de manera global.

1. **Limpiar y Compilar el Proyecto**
   Abre una terminal en la raíz del proyecto y ejecuta:

   ```bash
   ./gradlew clean build
   ```

   *Nota: Si estás en Windows, utiliza `gradlew.bat clean build`.*

2. **Ejecutar la Aplicación**
   Para iniciar el servidor local, utiliza:

   ```bash
   ./gradlew bootRun
   ```

   La aplicación arrancará y estará disponible por defecto en el puerto **8081** (como se configuró en `application.properties`).

## Detalles de los Servicios (Endpoints)

La API local expone los siguientes endpoints que interactúan con PetStore:

### 1. Obtener una mascota (GET)

Obtiene los detalles de una mascota existente desde la API externa utilizando su ID.

- **URL**: `GET http://localhost:8081/api/pet/{petId}`
- **Ejemplo de petición**:

  ```bash
  curl http://localhost:8081/api/pet/77777
  ```

- **Respuesta esperada** (`PetResponse`):

  ```json
  {
      "id": 12121,
      "name": "Rambo",
      "status": "available"
  }
  ```

### 2. Agregar una mascota (POST)

Registra una nueva mascota en la API externa y devuelve una respuesta estructurada que incluye un identificador único de transacción generado localmente.

- **URL**: `POST http://localhost:8081/api/pet`
- **Headers**: `Content-Type: application/json`
- **Body Request** (`PetRequest`):

  ```json
  {
      "id": 12121,
      "name": "Rambo",
      "status": "available"
  }
  ```

- **Ejemplo de petición**:

  ```bash
  curl -X POST http://localhost:8081/api/pet \
  -H "Content-Type: application/json" \
  -d '{"id": 77777, "name": "Rambo", "status": "available"}'
  ```

- **Respuesta esperada** (`AddPetResponse`):

  ```json
  {
      "transactionId": "f47ac10b-58cc-4372-a567-0e02b2c3d479",
      "dateCreated": "2026-07-01T12:00:00.123456",
      "status": "available",
      "name": "Rambo"
  }
  ```

  *Nota: El `transactionId` es un UUIDv4 generado dinámicamente y el `dateCreated` toma la fecha y hora exacta de tu sistema.*

## Consideraciones Adicionales

- La aplicación hace uso intensivo de **Lombok** para reducir el código repetitivo en los Modelos (uso de `@Data`, `@Builder`, etc.) y facilitar la inyección de Loggers (`@Slf4j`).
- Todos los eventos de petición (GET y POST) imprimen un log en la consola de Spring Boot antes de retornar la respuesta al cliente.
- Si se busca un `petId` que no existe en el sistema de PetStore, la API arrojará una excepción tipo `RuntimeException` capturada que mostrará en la traza un `404 Not Found`.
