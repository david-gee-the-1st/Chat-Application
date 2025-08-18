package com.example.messenger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller     //spring mvc controller, we'll use to handle web requests
public class WebsocketController {
    private final SimpMessagingTemplate simpMessagingTemplate;
    private final WebSocketSessionManager webSocketSessionManager;

    @Autowired
    public WebsocketController(SimpMessagingTemplate simpMessagingTemplate, WebSocketSessionManager webSocketSessionManager) {
        this.simpMessagingTemplate = simpMessagingTemplate;
        this.webSocketSessionManager = webSocketSessionManager;
    }

    @MessageMapping("/message")     // "/app/message"
    public void handleMessage(Message message){
        System.out.println("Received message from user: " + message.getUser() + ": " + message.getMessage());
        simpMessagingTemplate.convertAndSend("/topic/messages", message);
        System.out.println("Sent message to /topic/messages: " + message.getUser() + ": " + message.getMessage());
    }

    @MessageMapping("/connect")     // "/app/connect"
    public void connectUser(String username){
        webSocketSessionManager.addUser(username);
        webSocketSessionManager.broadcastActiveUsers();
        System.out.println("Connected user: " + username);
    }

    @MessageMapping("/disconnect")      // "/app/disconnect"
    public void disconnectUser(String username){
        webSocketSessionManager.removeUser(username);
        webSocketSessionManager.broadcastActiveUsers();
        System.out.println("Disconnected user: " + username);
    }
}
