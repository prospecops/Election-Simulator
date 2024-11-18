package gui;

import model.Election;

import javax.swing.*;
import java.awt.*;

public class ElectionSetUp {
    private JPanel electionSetUpPanel;
    private PoliticalPartyPanel politicalPartyPanel;
    private CandidatePanel candidatePanel;
    private FilterElectionPanel filterElectionPanel;

    public ElectionSetUp() {
        electionSetUpPanel = new JPanel(new BorderLayout());
        electionSetUpPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY)); // Outer border for the whole setup

        JLabel titleLabel = new JLabel("Setup Election", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        electionSetUpPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));

        // Initialize panels
        politicalPartyPanel = new PoliticalPartyPanel(this);
        candidatePanel = new CandidatePanel();
        filterElectionPanel = new FilterElectionPanel();

        // Wrap panels with labels and borders
        centerPanel.add(wrapWithLabelAndBorder(politicalPartyPanel.getPanel(), "Create Political Party"));
        centerPanel.add(wrapWithLabelAndBorder(candidatePanel.getPanel(), "Create Candidate"));
        centerPanel.add(wrapWithLabelAndBorder(filterElectionPanel.getPanel(), "Filter Election"));

        electionSetUpPanel.add(centerPanel, BorderLayout.CENTER);
    }

    private JPanel wrapWithLabelAndBorder(JPanel panel, String labelText) {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JLabel label = new JLabel(labelText, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        wrapper.add(label, BorderLayout.NORTH);
        wrapper.add(panel, BorderLayout.CENTER);

        return wrapper;
    }

    public JPanel getPanel() {
        return electionSetUpPanel;
    }

    public void setElection(Election election) {
        politicalPartyPanel.setElection(election);
        candidatePanel.setElection(election);
        filterElectionPanel.setElection(election);
    }

    public void refreshFilters() {
        filterElectionPanel.refreshPoliticalPartyFilter();
    }
    
}
