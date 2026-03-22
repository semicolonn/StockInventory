/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package stockinventoryapp;

import javax.swing.*; 
import java.awt.*; 
import java.awt.event.*; 

public class VerticalScrollBarDemo { 
	public static void main(String[] args) { 
		SwingUtilities.invokeLater(() -> { 
			JFrame frame = new JFrame("Vertical ScrollBar Demo"); 
			frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
			frame.setSize(400, 300); 

			// Create a panel to hold the content 
			JPanel contentPanel = new JPanel(); 
			contentPanel.setLayout(new BorderLayout()); 

			// Create a JTextArea for displaying text 
			JTextArea textArea = new JTextArea(10, 40); 
			textArea.setWrapStyleWord(true); 
			textArea.setLineWrap(true); 

			// Add the text area to a JScrollPane with a vertical scrollbar 
			JScrollPane scrollPane = new JScrollPane(textArea, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER); 

			// Create a vertical scrollbar 
			JScrollBar verticalScrollBar = scrollPane.getVerticalScrollBar(); 

			// Add a button to simulate content updates 
			JButton addButton = new JButton("Add Text"); 
			addButton.addActionListener(new ActionListener() { 
				@Override
				public void actionPerformed(ActionEvent e) { 
					// Append text to the JTextArea 
					textArea.append("JScrollBar Example.\n"); 
				} 
			}); 

			// Add components to the content panel 
			contentPanel.add(scrollPane, BorderLayout.CENTER); 
			contentPanel.add(addButton, BorderLayout.SOUTH); 

			// Add the content panel to the frame 
			frame.add(contentPanel); 

			frame.setVisible(true); 
		}); 
	} 
} 
