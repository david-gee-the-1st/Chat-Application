package com.example.messenger.client;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class ClientGUI extends JFrame {
    private JPanel connectedUsersPanel;      //think od it as a div

    public ClientGUI(String username){
        super("User: " + username);

        setSize(1218,685);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e)
            {
                int choice = JOptionPane.showConfirmDialog(ClientGUI.this,"Are you sure you want to close this?", "Exit", JOptionPane.YES_NO_OPTION);

                if(choice == JOptionPane.YES_OPTION){
                    System.exit(0);
                }
            }
        });

        getContentPane().setBackground(Utilities.PRIMARY_COLOR);
        addGuiComponents();
    }

    private void addGuiComponents(){
        addConnectedUsersComponents();
    }

    private void addConnectedUsersComponents(){
       connectedUsersPanel = new JPanel();
       connectedUsersPanel.setLayout(new BoxLayout(connectedUsersPanel, BoxLayout.Y_AXIS));
       connectedUsersPanel.setBackground(Utilities.SECONDARY_COLOR);
       connectedUsersPanel.setPreferredSize(new Dimension(200, getHeight()));

       JLabel connectedUsersLabel = new JLabel("Connected Users");
       connectedUsersLabel.setFont(new Font("Arial", Font.BOLD, 20));
       connectedUsersLabel.setForeground(Utilities.TEXT_COLOR);
       connectedUsersPanel.add(connectedUsersLabel);

       add(connectedUsersPanel,BorderLayout.WEST);
    }
}
