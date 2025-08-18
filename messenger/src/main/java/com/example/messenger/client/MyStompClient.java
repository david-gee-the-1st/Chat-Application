package com.example.messenger.client;

import com.example.messenger.Message;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandler;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;
import org.springframework.web.socket.sockjs.client.SockJsClient;
import org.springframework.web.socket.sockjs.client.Transport;
import org.springframework.web.socket.sockjs.client.WebSocketTransport;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class MyStompClient {

    private StompSession stompSession;  /* Contains methods for sending messages,
                                         manging connections and
                                         subscribing to routes*/
    private String username;

    public MyStompClient(String username) throws ExecutionException, InterruptedException {
        this.username = username;

        List<Transport> transports = new ArrayList<>();
        transports.add(new WebSocketTransport(new StandardWebSocketClient()));  //Allow sockJS to communicate with the websocket server.

        SockJsClient sockJsClient = new SockJsClient(transports);
        WebSocketStompClient stompClient = new WebSocketStompClient(sockJsClient);
        stompClient.setMessageConverter(new MappingJackson2MessageConverter());

        StompSessionHandler stompSessionHandler = new MyStompSessionHandler(username);
        String url = "ws://localhost:8080/ws";  //Utilizing ws:// for websocket

        stompSession = stompClient.connectAsync(url, stompSessionHandler).get();
    }

    public void sendMesssage(Message message)
    {
        try{
            stompSession.send("/app/message", message);
            System.out.println("Sent message: " + message.getMessage());
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    /*Method linked to the '@MessageMapping' where it removes the
    username from the list, and broadcast the updated list*/
    public void disconnectUser(String username){
        stompSession.send("/app/disconnect", username);
        System.out.println("Disconnected user: " + username);
    }
}
