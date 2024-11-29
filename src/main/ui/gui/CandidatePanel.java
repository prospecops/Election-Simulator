package ui.gui;

import model.Candidate;
import model.Constituency;
import model.Election;
import model.PoliticalParty;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

// CandidatePanel which is responsible for handling new candidate creation
public class CandidatePanel {
    private JPanel panel;
    private CardLayout cardLayout;
    private JPanel cardPanel;
    private Election currElection;
    private PoliticalParty politicalParty;
    private Constituency constituency;
    private Integer votesRecevied;

    // Card 1 components
    private JTextField candidateNameField;
    private JButton nextButton;

    // Card 2 components
    private JList<String> partyList;
    private JButton selectPartyButton;

    // Card 3 components
    private JList<String> constituencyList;
    private JButton selectConstituencyButton;

    // Card 4 components
    private JTextField votesField;
    private JButton createCandidateButton;

    // Selected data
    private String selectedCandidateName;
    private String selectedPartyName;
    private String selectedConstituencyName;

    /*
     * EFFECTS: Constructs the CandidatePanel, initializes the main panel
     */
    public CandidatePanel() {
        panel = new JPanel(new BorderLayout());

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // Candidate name input
        initializeCard1();
        // Political party selection
        initializeCard2();
        // Constituency selection
        initializeCard3();
        // Votes received input
        initializeCard4();

        panel.add(cardPanel, BorderLayout.CENTER);

        // disabled until an election is selected
        setPanelEnabled(false);
    }

    public JPanel getPanel() {
        return panel;
    }

    /*
     * MODIFIES: this
     * EFFECTS: Initializes Card 1 which allows user to add candidate name, adds an
     * action listener.
     */
    private void initializeCard1() {
        JPanel card1 = new JPanel(new FlowLayout());

        JLabel nameLabel = new JLabel("Candidate Name:");
        candidateNameField = new JTextField(10);
        nextButton = new JButton("Next");

        card1.add(nameLabel);
        card1.add(candidateNameField);
        card1.add(nextButton);

        cardPanel.add(card1, "card1");
        setupCard1ActionListener();
    }

    /*
     * MODIFIES: this
     * EFFECTS: Adds an action listener for the next button in Card 1.
     * If the name is valid, then store it and displays a
     * confirmation message, and switches to Card 2 while refreshing the party list.
     */
    private void setupCard1ActionListener() {
        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String candidateName = candidateNameField.getText().trim();
                if (candidateName.isEmpty()) {
                    JOptionPane.showMessageDialog(panel, "Please enter a valid candidate name.");
                } else {
                    selectedCandidateName = candidateName;
                    JOptionPane.showMessageDialog(panel, "Candidate name entered: " + selectedCandidateName);
                    cardLayout.show(cardPanel, "card2");
                    refreshPartyList();
                }
            }
        });
    }

    /*
     * MODIFIES: this
     * EFFECTS: Initializes Card 2 which allows the user to select a political
     * party,
     * adds an action listener.
     */
    private void initializeCard2() {
        JPanel card2 = new JPanel(new BorderLayout());

        JLabel partyLabel = new JLabel("Select Political Party", SwingConstants.CENTER);
        partyList = new JList<>();
        JScrollPane scrollPane = new JScrollPane(partyList);
        scrollPane.setPreferredSize(new Dimension(200, 150));
        selectPartyButton = new JButton("Confirm Selection");

        card2.add(partyLabel, BorderLayout.NORTH);
        card2.add(scrollPane, BorderLayout.CENTER);
        card2.add(selectPartyButton, BorderLayout.SOUTH);

        cardPanel.add(card2, "card2");
        setupCard2ActionListener();
    }

    /*
     * MODIFIES: this
     * EFFECTS: Adds an action listener for the Confirm Selection button in Card 2.
     * If valid, stores the party and displays a confirmation message, and switches
     * to Card 3 while refreshing the constituency list.
     */
    private void setupCard2ActionListener() {
        selectPartyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedParty = partyList.getSelectedValue();
                int selectedIndex = partyList.getSelectedIndex();
                String indexString = String.valueOf(selectedIndex);
                politicalParty = currElection.getPoliticalPartyByIndex(indexString);
                selectedPartyName = selectedParty;
                if (politicalParty == null) {
                    JOptionPane.showMessageDialog(panel, "Please select a political party.");
                } else {
                    JOptionPane.showMessageDialog(panel, "Political party selected: " + selectedParty);
                    cardLayout.show(cardPanel, "card3");
                    refreshConstituencyList();
                }
            }
        });
    }

    /*
     * MODIFIES: this
     * EFFECTS: Initializes Card 3 which allows the user to select a constituency,
     * and adds an action listener.
     */
    private void initializeCard3() {
        JPanel card3 = new JPanel(new BorderLayout());

        JLabel constituencyLabel = new JLabel("Select Constituency", SwingConstants.CENTER);
        constituencyList = new JList<>();
        JScrollPane scrollPane = new JScrollPane(constituencyList);
        scrollPane.setPreferredSize(new Dimension(200, 150));
        selectConstituencyButton = new JButton("Confirm Selection");

        card3.add(constituencyLabel, BorderLayout.NORTH);
        card3.add(scrollPane, BorderLayout.CENTER);
        card3.add(selectConstituencyButton, BorderLayout.SOUTH);

        cardPanel.add(card3, "card3");
        setupCard3ActionListener();
    }

    /*
     * MODIFIES: this
     * EFFECTS: Adds an action listener for the "Confirm Selection" button in Card
     * 3.
     * If valid, stores the constituency and displays a confirmation message, and
     * switches to Card 4.
     */
    private void setupCard3ActionListener() {
        selectConstituencyButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedConstituency = constituencyList.getSelectedValue();
                int selectedIndex = constituencyList.getSelectedIndex();
                String indexString = String.valueOf(selectedIndex);
                constituency = currElection.getConstituencyByIndex(indexString);

                if (constituency == null) {
                    JOptionPane.showMessageDialog(panel, "Please select a constituency.");
                } else {
                    selectedConstituencyName = selectedConstituency;
                    JOptionPane.showMessageDialog(panel, "Constituency selected: " + selectedConstituency);
                    cardLayout.show(cardPanel, "card4");
                }
            }
        });
    }

    /*
     * MODIFIES: this
     * EFFECTS: Initializes Card 4 which allows the user to input the number of
     * votes received and adds an action listener
     */
    private void initializeCard4() {
        JPanel card4 = new JPanel(new FlowLayout());

        JLabel votesLabel = new JLabel("Enter Votes Received:");
        votesField = new JTextField(10);
        createCandidateButton = new JButton("Create Candidate");

        card4.add(votesLabel);
        card4.add(votesField);
        card4.add(createCandidateButton);

        cardPanel.add(card4, "card4");
        setupCard4ActionListener();
    }

    /*
     * MODIFIES: this
     * EFFECTS: Adds an action listener for the Create Candidate button in Card 4.
     * If valid, creates a new candidate with the input data, resets the votes
     * field, and switches back to Card 1.
     */
    private void setupCard4ActionListener() {
        createCandidateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String votesText = votesField.getText().trim();
                votesRecevied = currElection.checkValidVotesReceivedQuantity(votesText);
                if (votesRecevied == null) {
                    JOptionPane.showMessageDialog(panel, "Invalid votes. Try again.");
                } else {
                    createAndAddCandidate(selectedCandidateName, politicalParty, constituency, votesRecevied);
                    votesField.setText("");
                    resetToFirstCard();
                }
            }
        });
    }

    /*
     * MODIFIES: this
     * EFFECTS: creates a new candidate and adds to the current election
     */
    private void createAndAddCandidate(String candidateName, PoliticalParty selectedPoliticalParty,
            Constituency selectedConstituency, Integer votesReceived) {
        Candidate newCandidate = new Candidate(candidateName, selectedPoliticalParty, selectedConstituency);
        newCandidate.setTotalCandidateVR(votesReceived);
        addCandidateHelper(newCandidate, selectedPoliticalParty, selectedConstituency);
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds candidate to election or informs via dialog if already added or
     * party
     * already present
     */
    private void addCandidateHelper(Candidate newCandidate, PoliticalParty candidatePoliticalParty,
            Constituency candidateConstituency) {
        if (candidateConstituency.checkPoliticalPartyInConstituency(candidatePoliticalParty)) {
            JOptionPane.showMessageDialog(panel,
                    "Political party " + newCandidate.getCandidatePoliticalParty().getPoliticalPartyName()
                            + " already has candidate in constituency");

        } else if (currElection.checkCandidateSimilarNameExists(newCandidate)) {
            JOptionPane.showMessageDialog(panel, "The candidate " + newCandidate.getCandidateName()
                    + " already exists in " + currElection.getElectionName());

        } else {
            currElection.addCandidate(newCandidate);
            JOptionPane.showMessageDialog(panel,
                    "Candidate '" + selectedCandidateName + "' created with:\n" + "Party: " + selectedPartyName + "\n"
                            + "Constituency: " + selectedConstituencyName + "\n" + "Votes Received: " + votesRecevied);

        }
    }

    /*
    * MODIFIES: this
    * EFFECTS: Updates the list of political parties displayed in the party list component,
    * then revalidates and repaints the party list.
    */
    private void refreshPartyList() {
        List<String> politicalPartyNames = currElection.getListPoliticalPartyNames();
        partyList.setListData(politicalPartyNames.toArray(new String[0]));
        partyList.revalidate();
        partyList.repaint();
    }

    /*
    * MODIFIES: this
    * EFFECTS: Updates the list of constituencies displayed in the constituency list component,
    * then revalidates and repaints the constituency list.
    */
    private void refreshConstituencyList() {
        List<String> constituencyNames = currElection.getListConstituenciesNames();
        constituencyList.setListData(constituencyNames.toArray(new String[0]));
        constituencyList.revalidate();
        constituencyList.repaint();
    }

    /*
    * MODIFIES: this
    * EFFECTS: Sets the current election for the candidate panel, enables the panel,
    * and resets the interface to show the first card with the candidate name field cleared.
    */
    public void setElection(Election election) {
        this.currElection = election;
        setPanelEnabled(true);
        resetToFirstCard();
    }

    /*
    * MODIFIES: this
    * EFFECTS: Resets the card layout to show the first card and clears the candidate name field.
    */
    private void resetToFirstCard() {
        cardLayout.show(cardPanel, "card1");
        candidateNameField.setText("");
    }

    /*
    * REQUIRES: enabled is not null
    * MODIFIES: this
    * EFFECTS: Enables all components in the candidate panel if enabled is true true, if false, sets it to
    disabled 
    */
    private void setPanelEnabled(boolean enabled) {
        panel.setEnabled(enabled);
        for (Component comp : panel.getComponents()) {
            comp.setEnabled(enabled);
        }
    }

}
