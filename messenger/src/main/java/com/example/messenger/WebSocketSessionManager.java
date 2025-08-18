package com.example.messenger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class WebSocketSessionManager {
    private final ArrayList<String> activeUsernames = new ArrayList<>();    //Store usernames for now, but later to changed to maps do disallow duplicates
    private final SimpMessagingTemplate simpMessagingTemplate;

    @Autowired
    public WebSocketSessionManager(SimpMessagingTemplate messagingTemplate){
        this.simpMessagingTemplate = messagingTemplate;     //spring follows simpleton design pattern so this simpMessage temp is the as websocketcontroller
    }

    public void addUser(String username){
        activeUsernames.add(username);
    }

    public void removeUser(String username){
        activeUsernames.remove(username);
    }
    public void broadcastActiveUsers(){
        simpMessagingTemplate.convertAndSend("/topic/active", activeUsernames);
        System.out.println("broadcast active users to /topic/active" + activeUsernames);
    }
}




