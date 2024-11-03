package gui;

import org.geotools.api.data.FileDataStore;
import org.geotools.api.data.FileDataStoreFinder;
import org.geotools.api.style.Style;
import org.geotools.map.FeatureLayer;
import org.geotools.map.MapContent;
import org.geotools.styling.SLD;
import org.geotools.swing.JMapPane;
import org.geotools.swing.tool.ZoomInTool;
import org.geotools.swing.tool.ZoomOutTool;
import org.geotools.swing.tool.PanTool;
import org.geotools.swing.tool.ScrollWheelTool;

import javax.swing.*;

import java.awt.BorderLayout;
import java.io.File;

public class MapDisplay extends JPanel{
    private JMapPane mapPane;
    private MapUIControls mapUIControls;
    private static final String SHAPE_FILE_PATH = "data/geospatial/FED_CA_2021_EN/FED_CA_2021_EN.SHP";

    public MapDisplay() {
        setLayout(new BorderLayout());

        // Create a panel with a vertical BoxLayout to stack title and toolbar
        JPanel topPanel = new JPanel();
        topPanel.setLayout(new BoxLayout(topPanel, BoxLayout.Y_AXIS));
        add(topPanel, BorderLayout.NORTH);


        // Add title label at the top
        JLabel titleLabel = new JLabel("Canada Electoral Districts - 2021", SwingConstants.CENTER);
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);
        topPanel.add(titleLabel);

        // Initialize MapUIControls and add toolbar/status bar
        mapUIControls = new MapUIControls();
        topPanel.add(mapUIControls.getToolbar());

        // Create and add the map pane
        mapPane = createMapPane();
        if (mapPane != null) {
            add(mapPane, BorderLayout.CENTER);  // Center for main map display

            //asdd scrooling
            ScrollWheelTool scrollTool = new ScrollWheelTool(mapPane);
            mapPane.setCursorTool(scrollTool);

            mapUIControls.setupCoordinateListener(mapPane);  // Set up coordinate display on the status bar
        }

        // Add the status label at the bottom
        add(mapUIControls.getStatusLabel(), BorderLayout.SOUTH);  // Status bar at the bottom
    }
        
    public JMapPane createMapPane() {
        try {
            // Load shapefile
            File shapeFile = new File(SHAPE_FILE_PATH);
            FileDataStore store = FileDataStoreFinder.getDataStore(shapeFile);
            var featureSource = store.getFeatureSource();

            // Create MapContent to hold the layers
            MapContent mapContent = new MapContent();
            mapContent.setTitle("Canada Electoral Districts - 2021");

            // Create and style the layer, then add to MapContent
            Style style = SLD.createSimpleStyle(featureSource.getSchema());
            FeatureLayer layer = new FeatureLayer(featureSource, style);
            mapContent.addLayer(layer);

            // Map display panel, GeoTools component responsible for rendering the map
            // uses MapContent to determine what to display
            return new JMapPane(mapContent);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,
                "Error loading shapefile: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
            return null;  // Return null if an error occurs
        }
    }
    
}
