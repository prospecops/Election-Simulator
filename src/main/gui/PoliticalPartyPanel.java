package gui;

import model.Election;
import model.PoliticalParty;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class PoliticalPartyPanel {
    private JPanel panel;
    private JTextField partyNameField;  // Input field for party name
    private JButton createPartyButton; // Button to create a new party
    private JList<String> partyList;   // List to display parties
    private Election currElection;     // Reference to the current election
    private ElectionSetUp electionSetUp; // Add a reference to ElectionSetUp


    public PoliticalPartyPanel(ElectionSetUp electionSetUp) {
        this.electionSetUp = electionSetUp;
        panel = new JPanel(new BorderLayout());

        // Input panel containing the text field and button
        partyNameField = new JTextField(20);
        createPartyButton = new JButton("Create Party");

        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("Party Name:"));
        inputPanel.add(partyNameField);
        inputPanel.add(createPartyButton);

        // Party list and its scroll pane
        partyList = new JList<>();
        JScrollPane scrollPane = new JScrollPane(partyList);

        panel.add(inputPanel, BorderLayout.CENTER);
        panel.add(scrollPane, BorderLayout.SOUTH);

        addCreatePartyActionListener();
    }

    private void addCreatePartyActionListener() {
        createPartyButton.addActionListener(e -> {
            String partyName = partyNameField.getText().trim();
            if (currElection == null) {
                JOptionPane.showMessageDialog(panel, "No election selected! Create or select an election first.");
            } else if (partyName.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Please enter a valid party name.");
            } else {
                // Debug: Print the Election instance
                System.out.println("Election instance before adding party: " + currElection);

                PoliticalParty newParty = new PoliticalParty(partyName);
                if (currElection.addPoliticalParty(newParty)) {
                    partyNameField.setText(""); // Clear input field
                    JOptionPane.showMessageDialog(panel, "Political party '" + partyName + "' added to the election!");
                    refreshPartyList(); // Refresh the party list
                    electionSetUp.refreshFilters(); // Notify ElectionSetUp to refresh filters
                    System.out.println(currElection.getListPoliticalPartyNames());
                } else {
                    JOptionPane.showMessageDialog(panel, "The Political Party '" + partyName + "' already exists.");
                }
            }
        });
    }

    private void refreshPartyList() {
        if (currElection != null) {
            List<String> partyNames = currElection.getListPoliticalPartyNames();
            partyList.setListData(partyNames.toArray(new String[0]));
            partyList.revalidate();
            partyList.repaint();
        }
    }

    public JPanel getPanel() {
        return panel;
    }

    public void setElection(Election election) {
        this.currElection = election;
        refreshPartyList();
    }
}
