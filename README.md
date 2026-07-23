# Notifications Library

Librería desarrollada en Java para el envío de notificaciones a través de múltiples canales y proveedores.

El objetivo principal fue construir una solución **framework agnostic**, extensible y fácil de mantener, aplicando principios SOLID y patrones de diseño que permitan incorporar nuevos canales o proveedores con el mínimo impacto sobre el código existente.

---

# Arquitectura

```
                                 Cliente
                                    │
                                    ▼
                         NotificationService
                                    │
                                    ▼
                      NotificationDispatcher
                                    │
          ┌─────────────────────────┼─────────────────────────┐
          ▼                         ▼                         ▼
 EmailChannelService        SmsChannelService        PushChannelService
          │                         │                         │
          ▼                         ▼                         ▼
   ProviderResolver         ProviderResolver         ProviderResolver
          │                         │                         │
          ▼                         ▼                         ▼
    SendGrid / Mailgun        Twilio / Nexmo      Firebase / OneSignal
```

La librería está dividida en cuatro responsabilidades principales:

- **NotificationDispatcher**: selecciona el canal de notificación adecuado.
- **ChannelService**: valida la solicitud y delega el envío.
- **ProviderResolver**: decide qué proveedor utilizar.
- **Provider**: implementa el envío concreto de la notificación.

---

# Características

- API unificada para todos los canales.
- Soporte para múltiples canales de notificación.
- Soporte para múltiples proveedores por canal.
- Selección automática de proveedores mediante pesos (*Weighted Selection*).
- Independiente de frameworks.
- Arquitectura extensible.
- Aplicación de principios SOLID.

---

# Organización del proyecto

```
api/
channel/
config/
example/
factory/
model/
provider/
resolver/
```

Cada paquete tiene una responsabilidad claramente definida.

---

# Flujo de una notificación

Cuando un cliente invoca:

```java
notificationService.send(request);
```

el flujo es el siguiente:

```
NotificationService
        │
        ▼
NotificationDispatcher
        │
        ▼
ChannelService
        │
        ▼
ProviderResolver
        │
        ▼
Provider
        │
        ▼
Proveedor externo
```

De esta manera el cliente desconoce completamente cómo se selecciona el canal y el proveedor.

---

# Selección de proveedores

Cada canal puede registrar uno o varios proveedores.

Por ejemplo, para Email:

- SendGrid
- Mailgun
- Amazon SES (futuro)

Si la solicitud especifica explícitamente un proveedor, éste será utilizado.

En caso contrario, la librería selecciona uno automáticamente utilizando un algoritmo basado en pesos (*Weighted Selection*).

Ejemplo:

| Proveedor | Peso |
|-----------|-----:|
| SendGrid  | 80 |
| Mailgun   | 20 |

En este escenario, aproximadamente el:

- 80% de las notificaciones utilizarán SendGrid.
- 20% utilizarán Mailgun.

Esto permite distribuir carga entre proveedores o realizar migraciones graduales sin modificar la lógica de negocio.

---

# Configuración

Los proveedores se registran mediante objetos `ProviderConfiguration`.

Ejemplo:

```java
NotificationConfiguration configuration =
        new NotificationConfiguration(

                List.of(
                        new ProviderConfiguration<>(
                                new SendGridEmailProvider("api-key"),
                                80),

                        new ProviderConfiguration<>(
                                new MailgunEmailProvider("api-key"),
                                20)
                ),

                List.of(
                        new ProviderConfiguration<>(
                                new TwilioSmsProvider("sid", "token"),
                                100)
                ),

                List.of(
                        new ProviderConfiguration<>(
                                new FirebasePushProvider("firebase-key"),
                                100)
                )
        );
```

La `NotificationServiceFactory` utiliza esta configuración para construir toda la infraestructura necesaria.

---

# Ejemplo de uso

```java
NotificationService notificationService =
        NotificationServiceFactory.create(configuration);

notificationService.send(
        new EmailRequest(
                "john@test.com",
                "Bienvenido",
                "Hola!",
                null
        ));
```

El cliente siempre utiliza la misma interfaz independientemente del canal.

---

# Decisiones de diseño

## API unificada

Toda la librería expone una única interfaz pública:

```java
NotificationService
```

El cliente no necesita conocer implementaciones concretas.

---

## Strategy

Se aplica el patrón Strategy en dos niveles.

### Selección del canal

```
NotificationDispatcher
        │
        ▼
ChannelNotificationService
```

Cada canal implementa su propia estrategia de envío.

---

### Selección del proveedor

```
ProviderResolver
        │
        ▼
Provider
```

El resolver decide qué proveedor utilizar según la configuración y el algoritmo de selección implementado.

---

## Factory

La creación de todos los componentes queda encapsulada en:

```
NotificationServiceFactory
```

De esta forma el cliente únicamente construye una configuración y obtiene una instancia completamente inicializada de `NotificationService`.

---

## Open/Closed Principle

Agregar un nuevo proveedor no requiere modificar la lógica existente.

Por ejemplo, para incorporar **Amazon SES** solamente sería necesario:

1. Implementar `EmailProvider`.
2. Registrar el proveedor en `NotificationConfiguration`.

No es necesario modificar:

- NotificationDispatcher
- EmailChannelService
- ProviderResolver
- NotificationService

---

## Dependency Inversion

Las clases de alto nivel dependen únicamente de abstracciones.

Ejemplos:

- NotificationService
- ChannelNotificationService
- ProviderResolver
- Provider

Esto facilita las pruebas y la incorporación de nuevas implementaciones.

---

# Posibles mejoras

La arquitectura permite incorporar nuevas funcionalidades sin modificar la estructura principal.

Algunas mejoras posibles son:

- Round Robin Provider Resolver.
- Failover Provider Resolver.
- Retry Policy.
- Circuit Breaker.
- Métricas.
- Configuración mediante JSON o YAML.
- Envío asíncrono.
- Integración con nuevos proveedores.

---
# Suposiciones de diseño

El enunciado deja abiertos algunos aspectos de la implementación, por lo que se tomaron las siguientes decisiones de diseño:

- Un canal puede tener registrados múltiples proveedores.
- La selección del proveedor se realiza mediante un `ProviderResolver`, desacoplando esta responsabilidad de los servicios de cada canal.
- Cuando la solicitud especifica un proveedor, dicho proveedor tiene prioridad sobre cualquier política de selección.
- Cuando no se especifica un proveedor, se utiliza un algoritmo de selección basado en pesos (*Weighted Selection*), configurado mediante `ProviderConfiguration`.
- Los pesos forman parte de la configuración de la librería y no de la implementación de cada proveedor, permitiendo modificar la distribución de tráfico sin cambiar el código.
- La construcción de la infraestructura queda encapsulada en `NotificationServiceFactory`, de modo que el cliente únicamente define la configuración y utiliza la interfaz unificada `NotificationService`.
- La librería fue diseñada para ser independiente de cualquier framework de inyección de dependencias, pudiendo integrarse tanto en aplicaciones Java puras como en proyectos Spring, Quarkus, Micronaut, entre otros.

---
# Requisitos

- Java 21
- Maven

---
# Ejecución del ejemplo

El proyecto incluye una clase de ejemplo que demuestra cómo configurar la librería y enviar notificaciones utilizando la API unificada.

Clase:

```
com.challenge.notifications.example.NotificationExample
```

Puede ejecutarse directamente desde cualquier IDE o utilizando Maven.

### Compilar el proyecto

```bash
mvn clean compile
```

### Ejecutar el ejemplo

Si se utiliza el plugin `exec-maven-plugin`:

```bash
mvn exec:java \
    -Dexec.mainClass="com.challenge.notifications.example.NotificationExample"
```

También puede ejecutarse directamente desde el IDE ejecutando el método:

```java
public static void main(String[] args)
```

de la clase `NotificationExample`.

> **Nota:** Los proveedores incluidos en este proyecto son implementaciones simuladas (*mock*) cuyo único objetivo es demostrar la arquitectura de la librería. En un escenario real, cada proveedor integraría la API correspondiente (SendGrid, Twilio, Firebase, etc.).