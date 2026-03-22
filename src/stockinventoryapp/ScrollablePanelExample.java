/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package stockinventoryapp;

import javax.swing.*;
import java.awt.*;

public class ScrollablePanelExample extends JFrame {
    public ScrollablePanelExample() {
        setTitle("Scrollable Panel Example");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panelContent = new JPanel();
        panelContent.setLayout(new BoxLayout(panelContent , BoxLayout.Y_AXIS));
        
        // Adding content to the panel
        for(int i = 0; i < 20; i++) {
            panelContent.add(new JLabel("Label " + i));
        }

        // Create a JScrollPane and add the panel to it
        JScrollPane scrollPane = new JScrollPane(panelContent);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        getContentPane().add(scrollPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ScrollablePanelExample().setVisible(true));
    }
}

