package gui;

import javax.swing.*;

import org.geotools.api.data.FileDataStore;
import org.geotools.api.data.FileDataStoreFinder;
import org.geotools.api.feature.simple.SimpleFeature;
import org.geotools.data.simple.SimpleFeatureIterator;

import model.Constituency;
import model.Election;
import model.ElectionSimulation;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ConfigureElections {
    private JPanel electionsPanel;
    private JTextField electionNameField;  
    private JButton createElectionButton;  
    private JPanel electionListPanel;
    private ElectionSimulation electionSimulation;
    private JList<String> electionList;
    List<String> constituencyNames;
    private JButton selectElectionButton;
    private ElectionControls electionControls;
    private static final String SHAPE_FILE_PATH = "data/geospatial/FED_CA_2021_EN/FED_CA_2021_EN.SHP";

    public ConfigureElections(ElectionSimulation electionSimulation, ElectionControls electionControls) {
        constituencyNames = new ArrayList<>();
        this.electionControls = electionControls;
        this.electionSimulation = electionSimulation;
        electionsPanel = new JPanel(new BorderLayout());

        createElectionsPanel();
        createElectionListPanel();
    }

    public void createElectionsPanel() {
        // this is the prompt label 
        JLabel promptLabel = new JLabel("Enter Name of new Election Scenario (e.g. NDP Winning)", SwingConstants.CENTER);
        electionNameField = new JTextField(25);
        createElectionButton = new JButton("Create Election");

        // this is the input panel where the button, and textfield for the election name are added
        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Election Name:"));
        inputPanel.add(electionNameField);
        inputPanel.add(createElectionButton);

        // add the prompt label at the top of the Elections Panel and input label in the middle
        electionsPanel.add(promptLabel, BorderLayout.NORTH);
        electionsPanel.add(inputPanel, BorderLayout.CENTER);

        createElectionActionListener();
    }

    // Method to handle election creation button click
    private void createElectionActionListener() {
        createElectionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String electionName = electionNameField.getText().trim();
                if (!electionName.isEmpty()) {
                    Election election = new Election(electionName);
                    initializeConstituencys();
                    for (String i: constituencyNames) {
                        Constituency constituency = new Constituency(i);
                        election.addConstituency(constituency);
                    }
                    electionSimulation.addElection(election);

                    electionNameField.setText("");   // Clear text field
                    JOptionPane.showMessageDialog(electionsPanel, "Election '" + electionName + "' created successfully!");
                    
                    // Refresh the election list after adding a new election
                    refreshElectionList();
                } else {
                    JOptionPane.showMessageDialog(electionsPanel, "Please enter a valid election name.");
                }
            }
        });
    }

    // initialize constituencys for the election
    private void initializeConstituencys() {
        // List<String> names = new ArrayList<>();
        try {
            File shapeFile = new File(SHAPE_FILE_PATH);
            FileDataStore store = FileDataStoreFinder.getDataStore(shapeFile);
            var featureSource = store.getFeatureSource();

            try (SimpleFeatureIterator iterator = featureSource.getFeatures().features()) {
                while (iterator.hasNext()) {
                    SimpleFeature feature = iterator.next();
                    String constituencyName = (String) feature.getAttribute("ED_NAMEE"); // Adjust attribute name if needed
                    constituencyNames.add(constituencyName);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // for (String i: names) {
        //     Constituency constituency = new Constituency(i);
        //     election.addConstituency(constituency);
        // }
    }

    // Method to create the election list panel
    public void createElectionListPanel() {
        electionListPanel = new JPanel(new BorderLayout());

        // This is for the election list panel
        JLabel electionListLabel = new JLabel("Select election below to configure", SwingConstants.CENTER);
        electionListPanel.add(electionListLabel, BorderLayout.NORTH);

        electionList = new JList<>();
        JScrollPane scrollPane = new JScrollPane(electionList);
        electionListPanel.add(scrollPane, BorderLayout.CENTER);

        // Button to confirm selection of an election
        selectElectionButton = new JButton("Confirm Selection");
        addSelectElectionActionListener();  // Set up ActionListener for selection button

        electionListPanel.add(selectElectionButton, BorderLayout.SOUTH);

        // Add the election list panel to the main elections panel
        electionsPanel.add(electionListPanel, BorderLayout.SOUTH);

        // Initial population of the list with existing elections
        refreshElectionList();
    }

    // Separate method to handle election selection button click
    private void addSelectElectionActionListener() {
        selectElectionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedElection = electionList.getSelectedValue();
                int selectedIndex = electionList.getSelectedIndex();
                if (selectedElection != null) {
                    String indexString = String.valueOf(selectedIndex);
                    Election currElection = electionSimulation.getElectionByIndex(indexString);  // Retrieve Election instance
                    electionControls.setElection(currElection);
                    

                    JOptionPane.showMessageDialog(electionsPanel, "You have selected the election: " + selectedElection);
                } else {
                    JOptionPane.showMessageDialog(electionsPanel, "Please select an election from the list.");
                }
            }
        });
    }

    // Method to refresh the election list display with the current elections
    private void refreshElectionList() {
        List<String> electionNames = electionSimulation.getListElectionsNames();
        electionList.setListData(electionNames.toArray(new String[0]));
        electionList.revalidate();
        electionList.repaint();
    }

    public JPanel getPanel() {
        return electionsPanel;
    }
}
