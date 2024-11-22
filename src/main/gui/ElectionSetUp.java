package gui;

import model.Election;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Represents the panel responsible for setting up an election, contains cardd for creation of 
//candidates and political parties and card for filtering and running elections
public class ElectionSetUp {
    private JPanel electionSetUpPanel;
    private PoliticalPartyPanel politicalPartyPanel;
    private CandidatePanel candidatePanel;
    private FilterElectionPanel filterElectionPanel;
    private RunElectionPanel runElectionPanel;
    private JPanel creationPanel;
    private JPanel actionCardPanel;
    private CardLayout creationCardLayout;
    private CardLayout actionCardLayout;

    /*
     * EFFECTS: Creates the ElectionSetUp panel, sets its layout, and initializes
     * components for setting up elections, filtering elections, and running
     * elections.
     */
    public ElectionSetUp() {
        // sets the main panel with a borderlayout and adds a border
        electionSetUpPanel = new JPanel(new BorderLayout());
        electionSetUpPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY)); // Outer border

        JLabel titleLabel = new JLabel("Setup Election", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        electionSetUpPanel.add(titleLabel, BorderLayout.NORTH);

        // Create and add the main content panel which will contain the cards
        JPanel mainContentPanel = createMainContentPanel();
        electionSetUpPanel.add(mainContentPanel, BorderLayout.CENTER);
    }

    /*
     * EFFECTS: returns the main panel for election setup
     */
    public JPanel getPanel() {
        return electionSetUpPanel;
    }

    /*
     * MODIFIES: this
     * EFFECTS: sets the election in all relevant panels
     */
    public void setElection(Election election) {
        politicalPartyPanel.setElection(election);
        candidatePanel.setElection(election);
        filterElectionPanel.setElection(election);
        runElectionPanel.setElection(election); // Set election for RunElectionPanel
    }

    /*
     * MODIFIES: this
     * EFFECTS: creates the main content panel and calls method createSwection and
     * createActionSection which creates their own panels and then adds them to
     * mainContentPanel. political parties, candidates, filtering elections, and
     * running elections.
     */
    private JPanel createMainContentPanel() {
        JPanel mainContentPanel = new JPanel(new BorderLayout());

        JPanel creationSection = creationSection();
        mainContentPanel.add(creationSection, BorderLayout.CENTER);

        JPanel actionSection = createActionSection();
        mainContentPanel.add(actionSection, BorderLayout.EAST);

        return mainContentPanel;
    }

    /*
     * this
     * EFFECTS: creates panel which has cardlayout and will contain the
     * politicalPartyPanel Candidate Panel
     */
    private JPanel creationSection() {
        creationCardLayout = new CardLayout();
        creationPanel = new JPanel(creationCardLayout);

        // Initialize panels
        politicalPartyPanel = new PoliticalPartyPanel(this);
        candidatePanel = new CandidatePanel();

        // Add panels to the card layout
        creationPanel.add(addLabelAndBorder(politicalPartyPanel.getPanel(), "Create Political Party"),
                "Create Political Party");
        creationPanel.add(addLabelAndBorder(candidatePanel.getPanel(), "Create Candidate"),
                "Create Candidate");

        // create and add the buttons to switch between the cards
        JPanel switchButtonPanel = createSwitchButtonPanel(
                creationCardLayout, creationPanel, "Create Political Party", "Create Candidate", FlowLayout.LEFT);

        // adds the buttons on top of the creation panel which has the cards
        JPanel creationSection = new JPanel(new BorderLayout());
        creationSection.add(switchButtonPanel, BorderLayout.NORTH);
        creationSection.add(creationPanel, BorderLayout.CENTER);

        return creationSection;
    }

    /*
     * this
     * EFFECTS: creates the action section panel which allows for filtering and
     * running elections
     */
    private JPanel createActionSection() {
        actionCardLayout = new CardLayout();
        actionCardPanel = new JPanel(actionCardLayout);

        filterElectionPanel = new FilterElectionPanel();
        runElectionPanel = new RunElectionPanel();

        actionCardPanel.add(addLabelAndBorder(filterElectionPanel.getPanel(), "Filter Elections"), "Filter Elections");
        actionCardPanel.add(addLabelAndBorder(runElectionPanel.getPanel(), "Run Elections"), "Run Elections");

        // create the buttons to switch between the cards
        JPanel switchButtonPanel = createSwitchButtonPanel(
                actionCardLayout, actionCardPanel, "Filter Elections", "Run Elections", FlowLayout.RIGHT);

        // add the buttons on top of the actionCardPanel which contains the cards
        JPanel actionSection = new JPanel(new BorderLayout());
        actionSection.add(switchButtonPanel, BorderLayout.NORTH);
        actionSection.add(actionCardPanel, BorderLayout.CENTER);

        return actionSection;
    }

    /*
     * MODIFIES: this
     * EFFECTS: creates a panel with buttons to switch between cards in the card
     * layout
     */
    private JPanel createSwitchButtonPanel(CardLayout cardLayout, JPanel cardPanel, String button1Text,
            String button2Text, int alignment) {
        JPanel switchButtonPanel = new JPanel(new FlowLayout(alignment, 10, 10));

        JButton button1 = new JButton(button1Text);
        JButton button2 = new JButton(button2Text);

        // adds the action listener for the first button
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, button1Text);
            }
        });

        // Add action listener for the second button
        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardPanel, button2Text);
            }
        });

        switchButtonPanel.add(button1);
        switchButtonPanel.add(button2);

        return switchButtonPanel;
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds a border and a title label on the panel
     */
    private JPanel addLabelAndBorder(JPanel panel, String labelText) {
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JLabel label = new JLabel(labelText, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 15));
        wrapper.add(label, BorderLayout.NORTH);
        wrapper.add(panel, BorderLayout.CENTER);

        return wrapper;
    }

    /*
     * MODIFIES: this
     * EFFECTS: refreshes the filters in the filter election panel
     */
    public void refreshFilters() {
        filterElectionPanel.refreshPoliticalPartyFilter();
    }
}
