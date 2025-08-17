package com.example.messenger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller     //spring mvc controller, we'll use to handle web requests
public class WebsocketController {
    private final SimpMessagingTemplate simpMessagingTemplate;

    @Autowired
    public WebsocketController(SimpMessagingTemplate simpMessagingTemplate) {
        this.simpMessagingTemplate = simpMessagingTemplate;
    }

    @MessageMapping("/message")     // "/app/message"
    public void handleMessage(Message message){
        System.out.println("Received message from user: " + message.getUser() + ": " + message.getMessage());
        simpMessagingTemplate.convertAndSend("/topic/message", message);
        System.out.println("Sent message to /topic/message: " + message.getUser() + ": " + message.getMessage());
    }
}
