package gui;

import model.Election;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Represents the panel for running an election and displaying its results
public class RunElectionPanel {
    private JPanel runElectionPanel; 
    private Election election;
    private JTextArea resultsTextArea; 

    /*
    * EFFECTS: Constructs the RunElectionPanel and adds functionality to display election results.
    */
    public RunElectionPanel() {
        runElectionPanel = new JPanel(new BorderLayout());

        JButton runElectionButton = new JButton("Run Election");
        runElectionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                displayElectionResults();
            }
        });

        resultsTextArea = new JTextArea(10, 30);
        resultsTextArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(resultsTextArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        runElectionPanel.add(runElectionButton, BorderLayout.NORTH);
        runElectionPanel.add(scrollPane, BorderLayout.CENTER);
    }


    /*
     * EFFECTS: Returns the main panel for the Run Election interface.
     */
    public JPanel getPanel() {
        return runElectionPanel;
    }

    /*
     * MODIFIES: this
     * EFFECTS: Sets the current election for this panel to display results from.
     */
    public void setElection(Election election) {
        this.election = election;
    }

    /*
     * MODIFIES: this
     * EFFECTS: displays the results of the election, otherwise dispalys error message if no election is set.
     */
    private void displayElectionResults() {
        if (election != null) {
            String results = election.getElectionResults(); 
            resultsTextArea.setText(results);
        } else {
            JOptionPane.showMessageDialog(runElectionPanel, "No election data available!", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

}
