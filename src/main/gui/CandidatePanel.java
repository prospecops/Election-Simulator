package gui;

import model.Candidate;
import model.Constituency;
import model.Election;
import model.PoliticalParty;

import javax.swing.*;

import java.awt.*;
import java.util.List;

public class CandidatePanel {
    private JPanel panel;
    private CardLayout cardLayout; // CardLayout to switch between panels
    private JPanel cardPanel; // Main panel containing cards
    private Election currElection; // Current Election instance
    // private String candidateName;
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

    public CandidatePanel() {
        panel = new JPanel(new BorderLayout());

        // Dynamic card panel for switching content
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        initializeCard1(); // Candidate name input
        initializeCard2(); // Political party selection
        initializeCard3(); // Constituency selection
        initializeCard4(); // Votes received input

        panel.add(cardPanel, BorderLayout.CENTER);

        // Initially, the panel will be disabled until an election is selected
        setPanelEnabled(false);
    }

    private void initializeCard1() {
        JPanel card1 = new JPanel(new FlowLayout());

        JLabel nameLabel = new JLabel("Candidate Name:");
        candidateNameField = new JTextField(20);
        nextButton = new JButton("Next");

        nextButton.addActionListener(e -> {
            String candidateName = candidateNameField.getText().trim();
            if (candidateName.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Please enter a valid candidate name.");
            } else {
                selectedCandidateName = candidateName; // Store the candidate name
                JOptionPane.showMessageDialog(panel, "Candidate name entered: " + selectedCandidateName);
                cardLayout.show(cardPanel, "card2"); // Switch to the next card
                refreshPartyList(); // Load the political parties into the list
            }
        });

        card1.add(nameLabel);
        card1.add(candidateNameField);
        card1.add(nextButton);

        cardPanel.add(card1, "card1");
    }

    private void initializeCard2() {
        JPanel card2 = new JPanel(new BorderLayout());

        JLabel partyLabel = new JLabel("Select Political Party", SwingConstants.CENTER);
        partyList = new JList<>();
        JScrollPane scrollPane = new JScrollPane(partyList);
        scrollPane.setPreferredSize(new Dimension(200, 150));

        selectPartyButton = new JButton("Confirm Selection");
        selectPartyButton.addActionListener(e -> {
            System.out.println("Election instance before selecting party: " + currElection);

            String selectedParty = partyList.getSelectedValue();
            System.out.println(selectedParty);
            int selectedIndex = partyList.getSelectedIndex();
            // politicalParty = currElection.getPoliticalPartyByIndex(selectedParty);
            String indexString = String.valueOf(selectedIndex);
            politicalParty = currElection.getPoliticalPartyByIndex(indexString);
            selectedPartyName = selectedParty; // Store the selected party name
            if (politicalParty == null) {
                JOptionPane.showMessageDialog(panel, "Please select a political party.");
            } else {
                JOptionPane.showMessageDialog(panel, "Political party selected: " + selectedParty);
                cardLayout.show(cardPanel, "card3"); // Switch to the next card
                refreshConstituencyList(); // Load constituencies into the list
            }
        });

        card2.add(partyLabel, BorderLayout.NORTH);
        card2.add(scrollPane, BorderLayout.CENTER);
        card2.add(selectPartyButton, BorderLayout.SOUTH);

        cardPanel.add(card2, "card2");
    }

    private void initializeCard3() {
        JPanel card3 = new JPanel(new BorderLayout());

        JLabel constituencyLabel = new JLabel("Select Constituency", SwingConstants.CENTER);

        // constituencyListModel = new DefaultListModel<>();
        constituencyList = new JList<>();
        JScrollPane scrollPane = new JScrollPane(constituencyList);
        scrollPane.setPreferredSize(new Dimension(200, 150));

        selectConstituencyButton = new JButton("Confirm Selection");
        selectConstituencyButton.addActionListener(e -> {
            String selectedConstituency = constituencyList.getSelectedValue();
            int selectedIndex = constituencyList.getSelectedIndex();
            String indexString = String.valueOf(selectedIndex);
            constituency = currElection.getConstituencyByIndex(indexString);
            // String selectedConstituency = String.valueOf(constituencyList.getSelectedIndex());
            // constituency = currElection.getConstituencyByIndex(selectedConstituency);
            if (constituency == null) {
                JOptionPane.showMessageDialog(panel, "Please select a constituency.");
            } else {
                selectedConstituencyName = selectedConstituency; // Store the selected constituency name
                JOptionPane.showMessageDialog(panel, "Constituency selected: " + selectedConstituency);
                cardLayout.show(cardPanel, "card4"); // Switch to the final card
            }
        });

        card3.add(constituencyLabel, BorderLayout.NORTH);
        card3.add(scrollPane, BorderLayout.CENTER);
        card3.add(selectConstituencyButton, BorderLayout.SOUTH);

        cardPanel.add(card3, "card3");
    }

    private void initializeCard4() {
        JPanel card4 = new JPanel(new FlowLayout());
    
        JLabel votesLabel = new JLabel("Enter Votes Received:");
        votesField = new JTextField(10);
        createCandidateButton = new JButton("Create Candidate");
    
        createCandidateButton.addActionListener(e -> {
            String votesText = votesField.getText().trim();
            votesRecevied = currElection.checkValidVotesReceivedQuantity(votesText);
            if (votesRecevied == null) {
                JOptionPane.showMessageDialog(panel, "Invalid votes. Try again.");
            }
            createAndAddCandidate(selectedCandidateName, politicalParty, constituency, votesRecevied);
            // try {
            //     int votes = Integer.parseInt(votesText);
            //     if (votes < 0) {
                    // JOptionPane.showMessageDialog(panel, "Votes received must be a positive number.");
            //     } else {
            // JOptionPane.showMessageDialog(panel, 
            //     "Candidate '" + selectedCandidateName + "' created with:\n" +
            //     "Party: " + selectedPartyName + "\n" +
            //     "Constituency: " + selectedConstituencyName + "\n" +
            //     "Votes Received: " + votesRecevied
            // );
            votesField.setText(""); // Reset the votes field
            resetToFirstCard(); // Reset to the first card
            //     }
            // } catch (NumberFormatException ex) {
            //     JOptionPane.showMessageDialog(panel, "Please enter a valid number for votes received.");
            // }
        });
    
        card4.add(votesLabel);
        card4.add(votesField);
        card4.add(createCandidateButton);
    
        cardPanel.add(card4, "card4");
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
     * EFFECTS: adds candidate to election or informs if already added or party already present
     */
    private void addCandidateHelper(Candidate newCandidate, PoliticalParty candidatePoliticalParty,
            Constituency candidateConstituency) {
        if (candidateConstituency.checkPoliticalPartyInConstituency(candidatePoliticalParty)) {
            JOptionPane.showMessageDialog(panel, "Political party " + newCandidate.getCandidatePoliticalParty().getPoliticalPartyName()
                    + " already has candidate in constituency");
            // System.out.println("Political party " + newCandidate.getCandidatePoliticalParty().getPoliticalPartyName()
            //         + " already has candidate in constituency");
        } else if (currElection.checkCandidateSimilarNameExists(newCandidate)) {
            JOptionPane.showMessageDialog(panel, "The candidate " + newCandidate.getCandidateName()
                    + " already exists in " + currElection.getElectionName());
            // System.out.println("The candidate " + newCandidate.getCandidateName()
            //         + " already exists in " + currElection.getElectionName());
        } else {
            currElection.addCandidate(newCandidate);
            JOptionPane.showMessageDialog(panel, 
            "Candidate '" + selectedCandidateName + "' created with:\n" +
            "Party: " + selectedPartyName + "\n" +
            "Constituency: " + selectedConstituencyName + "\n" +
            "Votes Received: " + votesRecevied
        );
            // JOptionPane.showMessageDialog(panel, "You have created candidate " + newCandidate.getCandidateName());
            // System.out.println("\nYou have created candidate " + newCandidate.getCandidateName());
        }
    }

    private void refreshPartyList() {
        List<String> politicalPartyNames = currElection.getListPoliticalPartyNames();
        partyList.setListData(politicalPartyNames.toArray(new String[0]));
        partyList.revalidate();
        partyList.repaint();
    
    }

    private void refreshConstituencyList() {
        List<String> constituencyNames = currElection.getListConstituenciesNames();
        constituencyList.setListData(constituencyNames.toArray(new String[0]));
        constituencyList.revalidate();
        constituencyList.repaint();
    }


    public JPanel getPanel() {
        return panel;
    }

    public void setElection(Election election) {
        this.currElection = election;
        setPanelEnabled(true); // Enable panel when an election is set
        resetToFirstCard(); // Reset to the first card when the election is set
    }

    private void resetToFirstCard() {
        cardLayout.show(cardPanel, "card1");
        candidateNameField.setText("");
    }

    private void setPanelEnabled(boolean enabled) {
        panel.setEnabled(enabled);
        for (Component comp : panel.getComponents()) {
            comp.setEnabled(enabled);
        }
    }
}
