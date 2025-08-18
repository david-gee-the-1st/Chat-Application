package com.example.messenger.client;

import javax.swing.*;
import java.util.concurrent.ExecutionException;

public class NoName {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                ClientGUI clientGUI = new ClientGUI("David");
                clientGUI.setVisible(true);
            }
        });
    }
}
