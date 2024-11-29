package ui.gui;

import model.Candidate;
import model.Constituency;
import model.Election;
import model.PoliticalParty;

import javax.swing.*;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

// FilterElectionPanel which is responsible for filtering by party, and constituency
public class FilterElectionPanel {
    private JPanel panel;
    private JList<String> displayList; 
    private JComboBox<String> constituencyFilterDropdown; 
    private JComboBox<String> partyFilterDropdown;
    private JButton viewCandidatesButton;
    private JButton viewPoliticalPartiesButton;
    private JButton viewConstituenciesButton;
    private Election currElection;
    private Constituency selectedConstituency;
    private PoliticalParty selectedPoliticalParty;

    /*
     * EFFECTS: Constructs the FilterElectionPanel, initializes components for
     * filtering and displaying
     * election data, and calls methods to create components and add action
     * listeners.
     */
    public FilterElectionPanel() {
        panel = new JPanel(new BorderLayout());
        JPanel filterPanel = initializeFilters();
        JPanel buttonAndDisplayPanel = initializeButtonsAndDisplay();

        panel.add(filterPanel, BorderLayout.NORTH);
        panel.add(buttonAndDisplayPanel, BorderLayout.CENTER);
    }

    /*
     * EFFECTS: Returns the main panel for the filter election interface.
     */
    public JPanel getPanel() {
        return panel;
    }

    /*
    * MODIFIES: this
    * EFFECTS: Initializes and returns a JPanel containing constituency and political party filters.
    */
    private JPanel initializeFilters() {
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));

        JLabel filterConstituencyLabel = new JLabel("Filter Constituency:");
        constituencyFilterDropdown = new JComboBox<>();
        constituencyFilterDropdown.setPreferredSize(new Dimension(150, 25));

        JLabel filterPartyLabel = new JLabel("Filter Political Party:");
        partyFilterDropdown = new JComboBox<>();
        partyFilterDropdown.setPreferredSize(new Dimension(150, 25));

        topPanel.add(filterConstituencyLabel);
        topPanel.add(constituencyFilterDropdown);

        JPanel middlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 5));
        middlePanel.add(filterPartyLabel);
        middlePanel.add(partyFilterDropdown);

        JPanel filterPanel = new JPanel(new BorderLayout());
        filterPanel.add(topPanel, BorderLayout.NORTH);
        filterPanel.add(middlePanel, BorderLayout.CENTER);

        return filterPanel;
    }

    /*
    * MODIFIES: this
    * EFFECTS: Initializes and returns a JPanel containing buttons and the display area for results,
    calls methods to add action listeners to filter buttons.
    */
    private JPanel initializeButtonsAndDisplay() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 2, 5));
        viewCandidatesButton = new JButton("View Candidates");
        viewPoliticalPartiesButton = new JButton("View Political Parties");
        viewConstituenciesButton = new JButton("View Constituencies");

        buttonPanel.add(viewCandidatesButton);
        buttonPanel.add(viewPoliticalPartiesButton);
        buttonPanel.add(viewConstituenciesButton);

        displayList = new JList<>();
        JScrollPane scrollPane = new JScrollPane(displayList);
        scrollPane.setPreferredSize(new Dimension(300, 200));

        addConstituencyFilterListener();
        addPartyFilterListener();
        addViewCandidatesListener();
        addViewPoliticalPartiesListener();
        addViewConstituenciesListener();

        JPanel buttonAndDisplayPanel = new JPanel(new BorderLayout());
        buttonAndDisplayPanel.add(buttonPanel, BorderLayout.NORTH);
        buttonAndDisplayPanel.add(scrollPane, BorderLayout.CENTER);

        return buttonAndDisplayPanel;
    }

    /*
    * MODIFIES: this
    * EFFECTS: Adds an action listener to the constituency filter dropdown to update 
    * the selected constituency and updates the display list
    */
    private void addConstituencyFilterListener() {
        constituencyFilterDropdown.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedValue = (String) constituencyFilterDropdown.getSelectedItem();
                if (selectedValue != null && currElection != null) {
                    if (selectedValue.equals("Select All")) {
                        selectedConstituency = null;
                    } else {
                        selectedConstituency = currElection.getConstituencyByIndex(
                                String.valueOf(constituencyFilterDropdown.getSelectedIndex() - 1));
                    }
                    selectedPoliticalParty = null;
                    partyFilterDropdown.setSelectedIndex(-1);
                    updateListWithFilters();
                }
            }
        });
    }

    /*
    * MODIFIES: this
    * EFFECTS: Adds an action listener to the political party filter dropdown to update 
    * the selected political party and update the display list
    */
    private void addPartyFilterListener() {
        partyFilterDropdown.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedValue = (String) partyFilterDropdown.getSelectedItem();
                if (selectedValue != null && currElection != null) {
                    if (selectedValue.equals("Select All")) {
                        selectedPoliticalParty = null;
                    } else {
                        selectedPoliticalParty = currElection.getPoliticalPartyByIndex(
                                String.valueOf(partyFilterDropdown.getSelectedIndex() - 1));
                    }
                    selectedConstituency = null;
                    constituencyFilterDropdown.setSelectedIndex(-1);
                    updateListWithFilters();
                }
            }
        });
    }

    /*
    * MODIFIES: this
    * EFFECTS: Adds an action listener to the View Candidates button to display the 
    * list of candidates based on the selected filters or all candidates if no filters selected
    */
    private void addViewCandidatesListener() {
        viewCandidatesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (currElection == null) {
                    JOptionPane.showMessageDialog(panel, "No election selected! Please select an election.");
                    return;
                }
                List<String> candidates;
                if (selectedPoliticalParty != null) {
                    candidates = extractCandidateNames(selectedPoliticalParty.getListPartyCandidates());
                } else if (selectedConstituency != null) {
                    candidates = extractCandidateNames(selectedConstituency.getConstituencyCandidates());
                } else {
                    candidates = currElection.getListCandidateNames();
                }
                updateList(candidates);
            }
        });
    }

    /*
    * MODIFIES: this
    * EFFECTS: Adds an action listener to the View Political Parties button to display 
    * the list of political parties based on the selected filters or all parties if no filters selected
    */
    private void addViewPoliticalPartiesListener() {
        viewPoliticalPartiesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (currElection == null) {
                    JOptionPane.showMessageDialog(panel, "No election selected! Please select an election.");
                    return;
                }
                List<String> parties;
                if (selectedConstituency != null) {
                    parties = extractPoliticalPartyNames(selectedConstituency.getConstituencyPoliticalPartys());
                } else {
                    parties = currElection.getListPoliticalPartyNames();
                }
                updateList(parties);
            }
        });
    }

    /*
    * MODIFIES: this
    * EFFECTS: Adds an action listener to the View Constituencies button to display 
    * the list of all constituencies in the current election.
    */
    private void addViewConstituenciesListener() {
        viewConstituenciesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (currElection == null) {
                    JOptionPane.showMessageDialog(panel, "No election selected! Please select an election.");
                    return;
                }
                List<String> constituencies = currElection.getListConstituenciesNames();
                updateList(constituencies);
            }
        });
    }

    /*
     * MODIFIES: this
     * EFFECTS: Updates the display list with the filtered results based on the
     * last selected filter or view button.
     */
    private void updateListWithFilters() {
        if (viewCandidatesButton.isEnabled()) {
            viewCandidatesButton.doClick();
        } else if (viewPoliticalPartiesButton.isEnabled()) {
            viewPoliticalPartiesButton.doClick();
        } else if (viewConstituenciesButton.isEnabled()) {
            viewConstituenciesButton.doClick();
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: Updates the display list with the provided items, and redraws teh component with its contents
     */
    private void updateList(List<String> items) {
        DefaultListModel<String> listModel = new DefaultListModel<>();
        for (String item : items) {
            listModel.addElement(item);
        }
        displayList.setModel(listModel);
        displayList.revalidate();
        displayList.repaint();
    }

    /*
     * EFFECTS: returns a list of candidate names from the given list
     * of candidates.
     */
    private List<String> extractCandidateNames(List<Candidate> candidates) {
        List<String> names = new ArrayList<>();
        for (Candidate c : candidates) {
            names.add(c.getCandidateName());
        }
        return names;
    }

    /*
     * EFFECTS: returns a list of political party names from the given
     * list of political parties.
     */
    private List<String> extractPoliticalPartyNames(List<PoliticalParty> parties) {
        List<String> names = new ArrayList<>();
        for (PoliticalParty p : parties) {
            names.add(p.getPoliticalPartyName());
        }
        return names;
    }

    /*
     * MODIFIES: this
     * EFFECTS: Sets the current election and updates the constituency and political party
     * dropdowns with the available options from the election. Resets any selected filters.
     */
    public void setElection(Election election) {
        this.currElection = election;
        constituencyFilterDropdown.removeAllItems();
        partyFilterDropdown.removeAllItems();
        selectedConstituency = null;
        selectedPoliticalParty = null;

        if (currElection != null) {
            constituencyFilterDropdown.addItem("Select All");
            List<String> constituencyNames = currElection.getListConstituenciesNames();
            for (String name : constituencyNames) {
                constituencyFilterDropdown.addItem(name);
            }

            partyFilterDropdown.addItem("Select All");
            List<String> politicalPartyNames = currElection.getListPoliticalPartyNames();
            for (String name : politicalPartyNames) {
                partyFilterDropdown.addItem(name);
            }
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: updates the political party filter dropdown to display only political parties
     * within the currently selected constituency or all parties if no constituency
     * is selected.
     */
    public void updatePoliticalPartyFilter() {
        if (currElection == null) {
            JOptionPane.showMessageDialog(panel, "No election selected! Please select an election.");
            return;
        }

        List<String> parties;
        if (selectedConstituency != null) {
            parties = extractPoliticalPartyNames(selectedConstituency.getConstituencyPoliticalPartys());
        } else {
            parties = currElection.getListPoliticalPartyNames();
        }

        partyFilterDropdown.removeAllItems();
        partyFilterDropdown.addItem("Select All");
        for (String party : parties) {
            partyFilterDropdown.addItem(party);
        }
    }
}
