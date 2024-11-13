package gui;

import model.Candidate;
import model.Constituency;
import model.Election;
import model.PoliticalParty;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class FilterElectionPanel {
    private JPanel panel;
    private JList<String> displayList; // To display candidates, political parties, etc.
    private JComboBox<String> constituencyFilterDropdown; // Dropdown for constituency filter
    private JComboBox<String> partyFilterDropdown; // Dropdown for political party filter
    private JButton viewCandidatesButton;
    private JButton viewPoliticalPartiesButton;
    private JButton viewConstituenciesButton;
    private Election currElection;
    private Constituency selectedConstituency;
    private PoliticalParty selectedPoliticalParty;

    public FilterElectionPanel() {
        panel = new JPanel(new BorderLayout());
        initializeComponents();
    }

    private void initializeComponents() {
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        // Filter Constituency Dropdown
        JLabel filterConstituencyLabel = new JLabel("Filter Constituency:");
        constituencyFilterDropdown = new JComboBox<>();
        constituencyFilterDropdown.setPreferredSize(new Dimension(200, 25));
        constituencyFilterDropdown.addActionListener(e -> {
            String selectedValue = (String) constituencyFilterDropdown.getSelectedItem();
            if (selectedValue != null && currElection != null) {
                if (selectedValue.equals("Select All")) {
                    selectedConstituency = null; // Deselect constituency filter
                } else {
                    selectedConstituency = currElection.getConstituencyByIndex(
                            String.valueOf(constituencyFilterDropdown.getSelectedIndex() - 1)
                    );
                }
                selectedPoliticalParty = null; // Reset political party selection
                partyFilterDropdown.setSelectedIndex(-1);
                updateListWithFilters();
            }
        });

        // Filter Political Party Dropdown
        JLabel filterPartyLabel = new JLabel("Filter Political Party:");
        partyFilterDropdown = new JComboBox<>();
        partyFilterDropdown.setPreferredSize(new Dimension(200, 25));
        partyFilterDropdown.addActionListener(e -> {
            String selectedValue = (String) partyFilterDropdown.getSelectedItem();
            if (selectedValue != null && currElection != null) {
                if (selectedValue.equals("Select All")) {
                    selectedPoliticalParty = null; // Deselect political party filter
                } else {
                    selectedPoliticalParty = currElection.getPoliticalPartyByIndex(
                            String.valueOf(partyFilterDropdown.getSelectedIndex() - 1)
                    );
                }
                selectedConstituency = null; // Reset constituency selection
                constituencyFilterDropdown.setSelectedIndex(-1);
                updateListWithFilters();
            }
        });

        topPanel.add(filterConstituencyLabel);
        topPanel.add(constituencyFilterDropdown);
        topPanel.add(filterPartyLabel);
        topPanel.add(partyFilterDropdown);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        viewCandidatesButton = new JButton("View Candidates");
        viewPoliticalPartiesButton = new JButton("View Political Parties");
        viewConstituenciesButton = new JButton("View Constituencies");

        buttonPanel.add(viewCandidatesButton);
        buttonPanel.add(viewPoliticalPartiesButton);
        buttonPanel.add(viewConstituenciesButton);

        displayList = new JList<>();
        JScrollPane scrollPane = new JScrollPane(displayList);
        scrollPane.setPreferredSize(new Dimension(300, 200));

        addActionListeners();

        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        panel.add(scrollPane, BorderLayout.SOUTH);
    }

    private void addActionListeners() {
        // View Candidates button
        viewCandidatesButton.addActionListener(e -> {
            if (currElection == null) {
                JOptionPane.showMessageDialog(panel, "No election selected! Please select an election.");
                return;
            }

            List<String> candidates;
            if (selectedPoliticalParty != null) {
                // Get candidates associated with the selected political party
                candidates = extractCandidateNames(selectedPoliticalParty.getListPartyCandidates());
            } else if (selectedConstituency != null) {
                // Get candidates associated with the selected constituency
                candidates = extractCandidateNames(selectedConstituency.getConstituencyCandidates());
            } else {
                // Get all candidates
                candidates = currElection.getListCandidateNames();
            }

            updateList(candidates);
        });

        // View Political Parties button
        viewPoliticalPartiesButton.addActionListener(e -> {
            if (currElection == null) {
                JOptionPane.showMessageDialog(panel, "No election selected! Please select an election.");
                return;
            }

            List<String> parties;
            if (selectedConstituency != null) {
                // Get political parties within the selected constituency
                parties = extractPoliticalPartyNames(selectedConstituency.getConstituencyPoliticalPartys());
            } else {
                // Fetch all political party names from the election
                parties = currElection.getListPoliticalPartyNames();
            }

            updateList(parties);
        });

        // View Constituencies button
        viewConstituenciesButton.addActionListener(e -> {
            if (currElection == null) {
                JOptionPane.showMessageDialog(panel, "No election selected! Please select an election.");
                return;
            }
            List<String> constituencies = currElection.getListConstituenciesNames();
            updateList(constituencies);
        });
    }

    private void updateListWithFilters() {
        // Automatically trigger the last clicked button's functionality
        if (viewCandidatesButton.isEnabled()) {
            viewCandidatesButton.doClick();
        } else if (viewPoliticalPartiesButton.isEnabled()) {
            viewPoliticalPartiesButton.doClick();
        } else if (viewConstituenciesButton.isEnabled()) {
            viewConstituenciesButton.doClick();
        }
    }

    private void updateList(List<String> items) {
        DefaultListModel<String> listModel = new DefaultListModel<>();
        for (String item : items) {
            listModel.addElement(item);
        }
        displayList.setModel(listModel);
        displayList.revalidate();
        displayList.repaint();
    }

    private List<String> extractCandidateNames(List<Candidate> candidates) {
        List<String> names = new ArrayList<>();
        for (Candidate c : candidates) {
            names.add(c.getCandidateName());
        }
        return names;
    }

    private List<String> extractPoliticalPartyNames(List<PoliticalParty> parties) {
        List<String> names = new ArrayList<>();
        for (PoliticalParty p : parties) {
            names.add(p.getPoliticalPartyName());
        }
        return names;
    }

    public JPanel getPanel() {
        return panel;
    }

    public void setElection(Election election) {
        this.currElection = election;
        constituencyFilterDropdown.removeAllItems();
        partyFilterDropdown.removeAllItems();
        selectedConstituency = null;
        selectedPoliticalParty = null;

        if (currElection != null) {
            constituencyFilterDropdown.addItem("Select All"); // Add "Select All" option for constituencies
            List<String> constituencyNames = currElection.getListConstituenciesNames();
            for (String name : constituencyNames) {
                constituencyFilterDropdown.addItem(name);
            }

            partyFilterDropdown.addItem("Select All"); // Add "Select All" option for political parties
            List<String> politicalPartyNames = currElection.getListPoliticalPartyNames();
            for (String name : politicalPartyNames) {
                partyFilterDropdown.addItem(name);
            }
        }
    }

    public void refreshPoliticalPartyFilter() {
        if (currElection == null) {
            JOptionPane.showMessageDialog(panel, "No election selected! Please select an election.");
            return;
        }

        List<String> parties;
        if (selectedConstituency != null) {
            // Get political parties within the selected constituency
            parties = extractPoliticalPartyNames(selectedConstituency.getConstituencyPoliticalPartys());
        } else {
            // Fetch all political party names from the election
            parties = currElection.getListPoliticalPartyNames();
        }

        // Update the dropdown
        partyFilterDropdown.removeAllItems();
        partyFilterDropdown.addItem("Select All"); // Add "Select All" option
        for (String party : parties) {
            partyFilterDropdown.addItem(party);
        }
    }
}
