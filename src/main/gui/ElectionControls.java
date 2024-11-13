package gui;

import java.awt.Color;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.JPanel;

import model.Election;
import model.ElectionSimulation;


public class ElectionControls {
    private JPanel electionControlsPanel;
    private ConfigureElections configureElections;
    private ElectionSetUp electionSetUp;
    private Election election;


    public ElectionControls(ElectionSimulation electionSimulation) {
        electionControlsPanel = new JPanel();
        electionControlsPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));

        configureElections = new ConfigureElections(electionSimulation);
        configureElections.getPanel().setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

        electionControlsPanel.add(configureElections.getPanel());

        // Add the ElectionSetUp panel on the right
        setUpElection();
    }

    public void setUpElection() {
        electionSetUp = new ElectionSetUp();
        configureElections.getPanel().setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

        electionControlsPanel.add(electionSetUp.getPanel());
    }

    public JPanel getPanel() {
        return electionControlsPanel;
    }

}
