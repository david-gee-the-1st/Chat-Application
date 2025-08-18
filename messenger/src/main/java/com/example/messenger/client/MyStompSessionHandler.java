package com.example.messenger.client;

import com.example.messenger.Message;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandlerAdapter;

import java.lang.reflect.Type;

public class MyStompSessionHandler extends StompSessionHandlerAdapter {
   private String username;

   public MyStompSessionHandler(String username){
       this.username = username;
   }

    @Override
    public void afterConnected(StompSession session, StompHeaders connectedHeaders) {
        System.out.println("Connected");
        session.send("/app/connect", username);
        try {
            session.subscribe("/topic/messages", new StompFrameHandler() {
                @Override
                public Type getPayloadType(StompHeaders headers) {
                    return Message.class;
                }

                @Override
                public void handleFrame(StompHeaders headers, Object payload) {
                    try {
                        if (payload instanceof Message) {
                            Message message = (Message) payload;
                            System.out.println("Received message from user: " + message.getUser() + ": " + message.getMessage());
                        } else {
                            System.out.println("Received unexpected payload type: " + payload.getClass());
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        System.out.println("Error processing message");
                    }
                }
            });
            System.out.println("Subscribed to /topic/messages"); // Should now print
        } catch (Exception e) {
            System.err.println("Failed to subscribe: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void handleTransportError(StompSession session, Throwable exception) {
        exception.printStackTrace();
    }
}
