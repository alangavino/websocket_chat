# Chat WebSocket Demo

## 📌 Descripción
Proyecto de ejemplo en **Spring Boot (Java 17)** que implementa un **chat simple en tiempo real** utilizando el protocolo **WebSocket**.  
Cada cliente que se conecta recibe un nombre automático (`Cliente 1`, `Cliente 2`, …) y puede enviar mensajes que se difunden a todos los usuarios conectados.  

---

## 🧩 Arquitectura por capas

- **Presentación**  
  - `chat.html` → Interfaz web simple para enviar y recibir mensajes.  
- **Aplicación / Configuración**  
  - `WebSocketConfig.java` → Registra el endpoint `/chat` y asocia el handler.  
- **Infraestructura / Comunicación**  
  - `ChatWebSocketHandler.java` → Gestiona sesiones, nombres de clientes y difusión de mensajes.  
- **Bootstrap**  
  - `ChatWebsocketDemoApplication.java` → Punto de entrada de la aplicación Spring Boot.  

---

## ⚙️ Tecnologías utilizadas
- **Java 17**
- **Spring Boot 4.1.0**
- **Spring WebSocket**
- **Maven** para gestión de dependencias

---

## 📂 Estructura del proyecto
