package ui.gui;

import javax.swing.*;

import model.ElectionSimulation;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// represents the panel responsible for naming and creating new simulation 
public class SimulatorControls extends JPanel {
    private CardLayout electionCard;
    private JPanel promptCard;
    private JPanel electionControlsCard;
    private JTextField simulationName;
    private JButton submitButton;
    private ElectionSimulation electionSimulation;

    /*
     * EFFECTS: Creates the Simulator controls, sets its layout and adds components 
     * to initialize the simulator controls panel
     */
    public SimulatorControls() {
        // Set up the card which has election simulation and election controls
        electionCard = new CardLayout();

        // sets the layout manager of simulator controls panel to election card
        // all components added to simulator controls will be managed by CardLayout
        setLayout(electionCard);

        // Create the initial prompt card and make it a border layout
        promptCard = new JPanel(new BorderLayout());
        JLabel promptLabel = new JLabel("Enter the name of your simulation (e.g. Canada 2025)", SwingConstants.CENTER);
        simulationName = new JTextField(20);
        submitButton = new JButton("Submit");

        // add input field and submit button to a new JPanel
        JPanel inputPanel = new JPanel();
        inputPanel.add(simulationName);
        inputPanel.add(submitButton);

        // add the promptLabel to the top and inputpanel to the centre of the promptCard
        promptCard.add(promptLabel, BorderLayout.NORTH);
        promptCard.add(inputPanel, BorderLayout.CENTER);

        // add the promptCard to the card
        add(promptCard, "PromptCard");

        // Set up ActionListener for the submit button
        setupSubmitButtonAction();

        // Create the election controls card (visible after prompt)
        // Show the prompt card initially
        electionCard.show(this, "PromptCard");
    }

    /*
     * MODIFIES: this
     * EFFECTS: upon button click calls createNewSimulation to create a new instance of the simulator 
     */
    private void setupSubmitButtonAction() {
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createNewSimulation();
            }
        });
    }

    /*
     * MODIFIES: this
     * EFFECTS: if field is empty will show show a dialog box indicating to enter a simulation name, 
     * otherwise it will create a new election simulation and show a 
     * dialog box with the simulation name and call function to create the elections 
     * controls card and then create then show the electioncard.
     */
    private void createNewSimulation() {
        String name = simulationName.getText().trim();
        if (!name.isEmpty()) {
            // Initialize simulation and show confirmation
            electionSimulation = ElectionSimulation.getInstance(name);
            JOptionPane.showMessageDialog(this, "Simulation named: " + name);

            // Switch to main controls view
            createElectionControlsCard();
            electionCard.show(this, "ElectionControlsCard");
        } else {
            JOptionPane.showMessageDialog(this, "Please enter a simulation name.");
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: creates the election controls card and sets its layout, passes the instance
     * of the election simulation to create the Election controls instance, then adds the
     * election controls to the election controls card, also adds a scrollpane on it.
     */
    private void createElectionControlsCard() {
        electionControlsCard = new JPanel();
        electionControlsCard.setLayout(new FlowLayout());

        // Pass the electionSimulation instance to ElectionControls
        ElectionControls electionControls = new ElectionControls(electionSimulation);
        electionControlsCard.add(electionControls.getPanel());
        JScrollPane scroolPane = new JScrollPane(electionControlsCard);

        add(scroolPane, "ElectionControlsCard");
    }
}
