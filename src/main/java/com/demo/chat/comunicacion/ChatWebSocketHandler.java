package com.demo.chat.comunicacion;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

public class ChatWebSocketHandler extends TextWebSocketHandler {
	
    private final CopyOnWriteArrayList<WebSocketSession> sessions = new CopyOnWriteArrayList<>();
    private final AtomicInteger clientCounter = new AtomicInteger(1);
    private final Map<WebSocketSession, String> clientNames = new HashMap<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        String clientName = "Cliente " + clientCounter.getAndIncrement();
        clientNames.put(session, clientName);
        sessions.add(session);

        // Avisar a todos que un nuevo cliente entró
        broadcast("🔵 " + clientName + " se ha conectado");
    }

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String clientName = clientNames.get(session);
        broadcast(clientName + ": " + message.getPayload()); //método auxiliar que envía un mensaje a todos los clientes conectados.
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, org.springframework.web.socket.CloseStatus status) { // cuando se desconecta, se avisa al resto.
        String clientName = clientNames.get(session);
        sessions.remove(session);
        clientNames.remove(session);

        // Avisar a todos que un cliente salió
        broadcast("🔴 " + clientName + " se ha desconectado");
    }

    private void broadcast(String msg) {
        for (WebSocketSession s : sessions) {
            if (s.isOpen()) {
                try {
                    s.sendMessage(new TextMessage(msg));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

//http://localhost:8080/chat.html

//"ws://localhost:8080/chat