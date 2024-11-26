package ui.gui;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JPanel;

import model.Election;
import model.ElectionSimulation;

// Represents the panel responsible for managing election controls, configuring elections and setting up an election
// Referenced StackOverflow for how to recursively disable all nested components
// https://stackoverflow.com/questions/13920279/how-do-i-recursively-disable-my-components-in-swing
public class ElectionControls {
    private JPanel electionControlsPanel;
    private ConfigureElections configureElections;
    private ElectionSetUp electionSetUp;

    /*
     * REQUIRES: election simulation is not null
     * MODIFIES: this
     * EFFECTS: creates the ElectionControls panel, sets its layout, and initializes
     * components for configuring elections and setting up elections.
     * Initially disables all panels until an election is selected.
     */
    public ElectionControls(ElectionSimulation electionSimulation) {
        electionControlsPanel = new JPanel();
        electionControlsPanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));

        // initializes the ConfigureElections panel with a border and adds it to the
        // controls
        configureElections = new ConfigureElections(electionSimulation, this);
        configureElections.getPanel().setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        electionControlsPanel.add(configureElections.getPanel());

        setUpElection();

        // calls method to disable panels
        setPanelsEnabled(false);
    }

    /*
     * MODIFIES: this
     * EFFECTS: initializes the ElectionSetUp panel, adds a border, and
     * adds it to the electionControlsPanel.
     */
    private void setUpElection() {
        this.electionSetUp = new ElectionSetUp();
        electionSetUp.getPanel().setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        electionControlsPanel.add(electionSetUp.getPanel());
    }

    /*
     * EFFECTS: returns the JPanel containing all election controls
     */
    public JPanel getPanel() {
        return electionControlsPanel;
    }

    /*
     * MODIFIES: this
     * EFFECTS: if the election is not null then it will set the election for the
     * ElectionSetUp panel
     * and call method to enable all panels in electionControlsPanel, otherwise
     * panels left disabled
     */
    public void setElection(Election election) {
        if (election != null) {
            electionSetUp.setElection(election);
            setPanelsEnabled(true); // Enable other panels when an election is selected
        }
    }

    /*
     * REQUIRES: enabled is not NULL;
     * MODIFIES: this
     * EFFECTS: calls enableDisablePanelComponents to enable components in ElectionSetUp panel if
     *  enabled is TRUE, if FAlSE, disables components
     */
    private void setPanelsEnabled(boolean enabled) {
        electionSetUp.getPanel().setEnabled(enabled);
        enableDisablePanelComponents(electionSetUp.getPanel(), enabled);
    }

    /*
     * MODIFIES: 
     * EFFECTS: recursively enables all components in the provided panel
     * and any nested panels if enabled is TRUE, otherwise disables components if enabled is false
     */
    private void enableDisablePanelComponents(Component component, boolean enabled) {
        component.setEnabled(enabled);
        if (component instanceof Container) {
            for (Component child : ((Container) component).getComponents()) {
                enableDisablePanelComponents(child, enabled);
            }
        }
    }
}
