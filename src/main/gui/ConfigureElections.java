package gui;

import javax.swing.*;

import org.geotools.api.data.FileDataStore;
import org.geotools.api.data.FileDataStoreFinder;
import org.geotools.api.feature.simple.SimpleFeature;
import org.geotools.data.simple.SimpleFeatureIterator;

import model.Constituency;
import model.Election;
import model.ElectionSimulation;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ConfigureElections {
    private static final String JSON_STORE = "./data/electionSimulation.json";
    private JPanel electionsPanel;
    private JTextField electionNameField;  
    private JButton createElectionButton;  
    private JPanel electionListPanel;
    private ElectionSimulation electionSimulation;
    private JList<String> electionList;
    private JButton selectElectionButton;
    private ElectionControls electionControls;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private List<String> constituencyNames;

    private static final String SHAPE_FILE_PATH = "data/geospatial/FED_CA_2021_EN/FED_CA_2021_EN.SHP";

    public ConfigureElections(ElectionSimulation electionSimulation, ElectionControls electionControls) {
        constituencyNames = new ArrayList<>();
        this.electionControls = electionControls;
        this.electionSimulation = electionSimulation;
        this.jsonWriter = new JsonWriter(JSON_STORE);
        this.jsonReader = new JsonReader(JSON_STORE);

        electionsPanel = new JPanel(new BorderLayout());

        createSaveLoadPanel();
        createElectionsPanel();
        createElectionListPanel();
    }

    private void createSaveLoadPanel() {
        JPanel saveLoadPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton saveButton = new JButton("Save Simulation");
        JButton loadButton = new JButton("Load Simulation");

        saveButton.addActionListener(e -> saveElectionSimulation());
        loadButton.addActionListener(e -> loadElectionSimulation());

        saveLoadPanel.add(saveButton);
        saveLoadPanel.add(loadButton);

        electionsPanel.add(saveLoadPanel, BorderLayout.NORTH);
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
        JPanel container = new JPanel(new BorderLayout());
        container.add(promptLabel, BorderLayout.NORTH);
        container.add(inputPanel, BorderLayout.CENTER);

        electionsPanel.add(container, BorderLayout.CENTER);

        createElectionActionListener();
    }

    private void createElectionActionListener() {
        createElectionButton.addActionListener(e -> {
            String electionName = electionNameField.getText().trim();
            if (!electionName.isEmpty()) {
                Election election = new Election(electionName);
                initializeConstituencys();
                for (String i : constituencyNames) {
                    Constituency constituency = new Constituency(i);
                    election.addConstituency(constituency);
                }
                electionSimulation.addElection(election);

                electionNameField.setText("");   // Clear text field
                JOptionPane.showMessageDialog(electionsPanel, "Election '" + electionName + "' created successfully!");
                refreshElectionList();
            } else {
                JOptionPane.showMessageDialog(electionsPanel, "Please enter a valid election name.");
            }
        });
    }

    private void initializeConstituencys() {
        try {
            File shapeFile = new File(SHAPE_FILE_PATH);
            FileDataStore store = FileDataStoreFinder.getDataStore(shapeFile);
            var featureSource = store.getFeatureSource();

            try (SimpleFeatureIterator iterator = featureSource.getFeatures().features()) {
                while (iterator.hasNext()) {
                    SimpleFeature feature = iterator.next();
                    String constituencyName = (String) feature.getAttribute("ED_NAMEE");
                    constituencyNames.add(constituencyName);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void createElectionListPanel() {
        electionListPanel = new JPanel(new BorderLayout());

        JLabel electionListLabel = new JLabel("Select election below to configure", SwingConstants.CENTER);
        electionListPanel.add(electionListLabel, BorderLayout.NORTH);

        electionList = new JList<>();
        JScrollPane scrollPane = new JScrollPane(electionList);
        electionListPanel.add(scrollPane, BorderLayout.CENTER);

        selectElectionButton = new JButton("Confirm Selection");
        addSelectElectionActionListener();

        electionListPanel.add(selectElectionButton, BorderLayout.SOUTH);

        electionsPanel.add(electionListPanel, BorderLayout.SOUTH);

        refreshElectionList();
    }

    private void addSelectElectionActionListener() {
        selectElectionButton.addActionListener(e -> {
            String selectedElection = electionList.getSelectedValue();
            int selectedIndex = electionList.getSelectedIndex();
            if (selectedElection != null) {
                String indexString = String.valueOf(selectedIndex);
                Election currElection = electionSimulation.getElectionByIndex(indexString);
                electionControls.setElection(currElection);

                JOptionPane.showMessageDialog(electionsPanel, "You have selected the election: " + selectedElection);
            } else {
                JOptionPane.showMessageDialog(electionsPanel, "Please select an election from the list.");
            }
        });
    }

    private void refreshElectionList() {
        List<String> electionNames = electionSimulation.getListElectionsNames();
        electionList.setListData(electionNames.toArray(new String[0]));
        electionList.revalidate();
        electionList.repaint();
    }

    private void saveElectionSimulation() {
        try {
            jsonWriter.open();
            jsonWriter.write(electionSimulation);
            jsonWriter.close();
            JOptionPane.showMessageDialog(electionsPanel, "Simulation saved successfully!");
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(electionsPanel, "Unable to write to file: " + JSON_STORE);
        }
    }

    private void loadElectionSimulation() {
        try {
            electionSimulation = jsonReader.read();
            JOptionPane.showMessageDialog(electionsPanel, "Simulation loaded successfully!");
            refreshElectionList();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(electionsPanel, "Unable to read from file: " + JSON_STORE);
        }
    }

    public JPanel getPanel() {
        return electionsPanel;
    }
}
