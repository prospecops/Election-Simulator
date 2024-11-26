package ui.gui;

import model.Election;
import model.PoliticalParty;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

// Represents the panel for creating political parties within an election
public class PoliticalPartyPanel {
    private JPanel panel;
    private JTextField partyNameField;
    private JButton createPartyButton;
    private JList<String> partyList;
    private Election currElection;
    private ElectionSetUp electionSetUp;

    /*
     * REQUIRES: electionSetUp is not null
     * EFFECTS: Constructs the PoliticalPartyPanel and adds components for adding
     * and viewing political parties,
     * calls a method to create the action listener for the create party button
     */
    public PoliticalPartyPanel(ElectionSetUp electionSetUp) {
        this.electionSetUp = electionSetUp;
        panel = new JPanel(new BorderLayout());

        partyNameField = new JTextField(10);
        createPartyButton = new JButton("Create Party");

        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("Party Name:"));
        inputPanel.add(partyNameField);
        inputPanel.add(createPartyButton);

        // this is the list of political parties and the scroll pane for displaying
        // party names
        partyList = new JList<>();
        JScrollPane scrollPane = new JScrollPane(partyList);

        panel.add(inputPanel, BorderLayout.CENTER);
        panel.add(scrollPane, BorderLayout.SOUTH);

        addCreatePartyActionListener();
    }

    /*
     * EFFECTS: Returns the main panel for the political party interface.
     */
    public JPanel getPanel() {
        return panel;
    }

    /*
     * MODIFIES: this
     * EFFECTS: Sets the current election and updates the displayed party list to
     * reflect
     * the parties in the newly selected election.
     */
    public void setElection(Election election) {
        this.currElection = election;
        refreshPartyList();
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds the ActionListener to the createPartyButton, if no election is
     * selected, displays an error message.
     * If a party is successfully created then refreshes the party list and notifies
     * ElectionSetUp to update filters.
     */
    private void addCreatePartyActionListener() {
        createPartyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String partyName = partyNameField.getText().trim();

                if (currElection == null) {
                    // Display error if no election is selected
                    JOptionPane.showMessageDialog(panel, "No election selected! Create or select an election first.");
                } else if (partyName.isEmpty()) {
                    JOptionPane.showMessageDialog(panel, "Please enter a valid party name.");
                } else {
                    PoliticalParty newParty = new PoliticalParty(partyName);
                    if (currElection.addPoliticalParty(newParty)) {
                        // Clear the input field and display success message
                        partyNameField.setText("");
                        JOptionPane.showMessageDialog(panel,
                                "Political party '" + partyName + "' added to the election!");

                        refreshPartyList();
                        electionSetUp.refreshFilters();
                    } else {
                        JOptionPane.showMessageDialog(panel, "The Political Party '" + partyName + "' already exists.");
                    }
                }
            }
        });
    }

    /*
     * MODIFIES: this
     * EFFECTS: Updates the list of political parties displayed
     */
    private void refreshPartyList() {
        if (currElection != null) {
            List<String> partyNames = currElection.getListPoliticalPartyNames();
            partyList.setListData(partyNames.toArray(new String[0]));
            partyList.revalidate();
            partyList.repaint();
        }
    }

}
