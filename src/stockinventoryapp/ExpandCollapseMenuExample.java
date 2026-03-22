
package stockinventoryapp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ExpandCollapseMenuExample extends JFrame {

    private JPanel mainMenuPanel;
    private JPanel submenuPanel;

    public ExpandCollapseMenuExample() {
        setTitle("Expand/Collapse Menu Example");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainMenuPanel = new JPanel();
        mainMenuPanel.setLayout(new BoxLayout(mainMenuPanel, BoxLayout.Y_AXIS));

        JButton expandCollapseButton = new JButton("Expand/Collapse");

        submenuPanel = new JPanel();
        submenuPanel.setLayout(new BoxLayout(submenuPanel, BoxLayout.Y_AXIS));
        submenuPanel.setVisible(false);  // Submenu initially collapsed

        for (int i = 1; i <= 5; i++) {
            submenuPanel.add(new JButton("Submenu Item " + i));
        }

        expandCollapseButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                submenuPanel.setVisible(!submenuPanel.isVisible());  // Toggle submenu visibility
            }
        });

        mainMenuPanel.add(expandCollapseButton);
        mainMenuPanel.add(submenuPanel);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(mainMenuPanel, BorderLayout.WEST);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ExpandCollapseMenuExample().setVisible(true));
    }
}
