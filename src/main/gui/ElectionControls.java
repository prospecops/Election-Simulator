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
    public ElectionControls(ElectionSimulation electionSimulation) {
        electionControlsPanel = new JPanel();
        electionControlsPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));

        configureElections = new ConfigureElections(electionSimulation, this);
        configureElections.getPanel().setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        electionControlsPanel.add(configureElections.getPanel());
        setUpElection();

        // Initially disable other panels until an election is selected
        setPanelsEnabled(false);
    }

    private void setUpElection() {
        this.electionSetUp = new ElectionSetUp();
        electionSetUp.getPanel().setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        electionControlsPanel.add(electionSetUp.getPanel());
    }

    public JPanel getPanel() {
        return electionControlsPanel;
    }

    public void setElection(Election election) {
        if (election != null) {
            electionSetUp.setElection(election);
            setPanelsEnabled(true); // Enable other panels when an election is selected
        }
    }

    private void setPanelsEnabled(boolean enabled) {
        electionSetUp.getPanel().setEnabled(enabled);
        enableDisablePanelComponents(electionSetUp.getPanel(), enabled);
    }

    private void enableDisablePanelComponents(JPanel panel, boolean enabled) {
        for (var component : panel.getComponents()) {
            component.setEnabled(enabled);
            if (component instanceof JPanel) {
                enableDisablePanelComponents((JPanel) component, enabled);
            }
        }
    }
}
