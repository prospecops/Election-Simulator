package ui.gui;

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

// Represents the Configure elections panel responsible for creating elections, saving, loading and selecting
// elections and also initializes the constituencies from shapefiles
// Referenced GeoTools documentation for how to work with geotools and swing and extract label text for shapefiles
// https://docs.geotools.org/stable/javadocs/org/geotools/swing/package-summary.html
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

    /*
     * REQUIRES: electionSimulation and electionControls are not null
     * EFFECTS: initializes the ConfigureElections panel, calls methods to allow for
     * saving and loading, creating elections, and displaying list of elections.
     */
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

    /*
     * EFFECTS: returns the main panel for configuring elections
     */
    public JPanel getPanel() {
        return electionsPanel;
    }

    /*
     * MODIFIES: this
     * EFFECTS: creates the save and load panel with buttons to save and load the
     * election simulation
     */
    private void createSaveLoadPanel() {
        JPanel saveLoadPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton saveButton = new JButton("Save Simulation");
        JButton loadButton = new JButton("Load Simulation");

        // Add ActionListener for saveButton
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveElectionSimulation();
            }
        });

        // Add ActionListener for loadButton
        loadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadElectionSimulation();
            }
        });

        saveLoadPanel.add(saveButton);
        saveLoadPanel.add(loadButton);

        electionsPanel.add(saveLoadPanel, BorderLayout.NORTH);
    }

    /*
     * MODIFIES: this
     * EFFECTS: creates the panel for creating new elections, adds components for
     * entering
     * an election name and a button for creating elections, and adds the panel to
     * the center
     * of electionsPanel
     */
    public void createElectionsPanel() {
        JLabel promptLabel = new JLabel("Enter Name of new Election Scenario (e.g. NDP Winning)",
                SwingConstants.CENTER);
        electionNameField = new JTextField(10);
        createElectionButton = new JButton("Create Election");

        JPanel inputPanel = new JPanel();
        inputPanel.add(new JLabel("Election Name:"));
        inputPanel.add(electionNameField);
        inputPanel.add(createElectionButton);

        JPanel container = new JPanel(new BorderLayout());
        container.add(promptLabel, BorderLayout.NORTH);
        container.add(inputPanel, BorderLayout.CENTER);

        electionsPanel.add(container, BorderLayout.CENTER);

        createElectionActionListener();
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds an ActionListener to the createElectionButton to create a new
     * election
     * with constituencies initialized from the shapefile, will display a dialog box
     * with the election name if successful, otherwise will ask to enter a valid
     * election name.
     */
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
                // clear the text field
                electionNameField.setText("");
                JOptionPane.showMessageDialog(electionsPanel, "Election '" + electionName + "' created successfully!");
                refreshElectionList();
            } else {
                JOptionPane.showMessageDialog(electionsPanel, "Please enter a valid election name.");
            }
        });
    }

    /*
     * MODIFIES: this
     * EFFECTS: initializes constituency names from the shapefile
     */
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

    /*
     * MODIFIES: this
     * EFFECTS: creates the panel for displaying the list of elections, adds a
     * scrollable
     * JList and a button for selecting an election, and adds the panel to the
     * bottom
     * of electionsPanel
     */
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

    /*
     * MODIFIES: this
     * EFFECTS: adds an ActionListener to the selectElectionButton to set the
     * currently
     * selected election in the electionControls
     */
    private void addSelectElectionActionListener() {
        selectElectionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedElection = electionList.getSelectedValue();
                int selectedIndex = electionList.getSelectedIndex();

                if (selectedElection != null) {
                    String indexString = String.valueOf(selectedIndex);
                    Election currElection = electionSimulation.getElectionByIndex(indexString);
                    electionControls.setElection(currElection);

                    JOptionPane.showMessageDialog(electionsPanel,
                            "You have selected the election: " + selectedElection);
                } else {
                    JOptionPane.showMessageDialog(electionsPanel, "Please select an election from the list.");
                }
            }
        });
    }

    /*
     * MODIFIES: this
     * EFFECTS: refreshes the election list in electionListPanel with the latest
     * elections, and
     */
    private void refreshElectionList() {
        List<String> electionNames = electionSimulation.getListElectionsNames();
        electionList.setListData(electionNames.toArray(new String[0]));

        //causes the component to redraw the list in case it changes
        electionList.revalidate();
        electionList.repaint();
    }

    /*
     * MODIFIES: this
     * EFFECTS: saves the election simulation to the JSON file, shows a dialog if
     * successful or not
     */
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

    /*
     * MODIFIES: this
     * EFFECTS: loads the election simulation from the JSON file, shows a
     * messagedialog is successful or not
     */
    private void loadElectionSimulation() {
        try {
            electionSimulation = jsonReader.read();
            JOptionPane.showMessageDialog(electionsPanel, "Simulation loaded successfully!");
            refreshElectionList();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(electionsPanel, "Unable to read from file: " + JSON_STORE);
        }
    }
}
