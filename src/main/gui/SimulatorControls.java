package gui;

import javax.swing.*;

import model.ElectionSimulation;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimulatorControls extends JPanel {
    private CardLayout cardLayout;
    private JPanel promptCard;
    private JPanel electionControlsCard;
    private JTextField simulationName;
    private JButton submitButton;
    private ElectionSimulation electionSimulation;


    public SimulatorControls() {
        // Set up the CardLayout
        cardLayout = new CardLayout();
        setLayout(cardLayout);

        // Create the initial prompt card and make it a border layout
        promptCard = new JPanel(new BorderLayout());
        JLabel promptLabel = new JLabel("Enter the name of your simulation (e.g. Canada 2025)", SwingConstants.CENTER);
        simulationName = new JTextField(25);
        submitButton = new JButton("Submit");

        // add the input features, button and textfield to an input panel
        JPanel inputPanel = new JPanel();
        inputPanel.add(simulationName);
        inputPanel.add(submitButton);
        
        //add the input prompt panel to the top and input panel to the centre of the card
        promptCard.add(promptLabel, BorderLayout.NORTH);
        promptCard.add(inputPanel, BorderLayout.CENTER);
        
        add(promptCard, "PromptCard");
        
        
        // Set up ActionListener for the submit button
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createNewSimulation();
            }
        });

        // Create the election controls card (visible after prompt)
        // Show the prompt card initially
        cardLayout.show(this, "PromptCard");
    }

    private void createNewSimulation() {
    String name = simulationName.getText().trim();
    if (!name.isEmpty()) {
        // Initialize simulation and show confirmation
        electionSimulation = ElectionSimulation.getInstance(name);
        JOptionPane.showMessageDialog(this, "Simulation named: " + name);

        // Switch to main controls view
        createElectionControlsCard();
        cardLayout.show(this, "ElectionControlsCard");
    } else {
        JOptionPane.showMessageDialog(this, "Please enter a simulation name.");
    }
    }
    
    // Method to create the main controls card
    private void createElectionControlsCard() {
        electionControlsCard = new JPanel();
        electionControlsCard.setLayout(new FlowLayout());

        // Pass the electionSimulation instance to ElectionControls
        ElectionControls electionControls = new ElectionControls(electionSimulation);
        electionControlsCard.add(electionControls.getPanel());

        add(electionControlsCard, "ElectionControlsCard");
    }


}
