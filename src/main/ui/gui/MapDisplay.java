package ui.gui;

import org.geotools.api.data.FileDataStore;
import org.geotools.api.data.FileDataStoreFinder;
import org.geotools.api.style.Fill;
import org.geotools.api.style.PolygonSymbolizer;
import org.geotools.api.style.Stroke;
import org.geotools.api.style.Style;
import org.geotools.api.style.TextSymbolizer;
import org.geotools.map.FeatureLayer;
import org.geotools.map.MapContent;
import org.geotools.styling.StyleBuilder;
import org.geotools.swing.JMapPane;
import org.geotools.swing.tool.PanTool;

import javax.swing.*;
import java.awt.BorderLayout;
import java.io.File;

// Represents the panel responsible for displaying the map of Canada Electoral Districts
// Uses GeoTools to render the map and set up UI controls for interaction
// Referenced GeoTools api documentation for how to style shapefiels 
//https://docs.geotools.org/latest/javadocs/org/geotools/api/style/package-summary.html
// References geotools
// https://docs.geotools.org/stable/javadocs/org/geotools/swing/package-summary.html
public class MapDisplay extends JPanel {
    private JMapPane mapPane; // GeoTools map pane for rendering the map
    private MapUIControls mapUIControls; // UI controls for interacting with the map

    private static final String SHAPE_FILE_PATH = "data/geospatial/FED_CA_2021_EN/FED_CA_2021_EN.SHP";

    /*
     * EFFECTS: creates the MapDisplay panel and initializes the layout, loads the
     * shapefile, and sets up the map and its UI controls.
     */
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
            add(mapPane, BorderLayout.CENTER);
            mapPane.setCursorTool(new PanTool());
            mapUIControls.setupZoomControls(mapPane);
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: Creates and initializes the map pane, loads the shapefile, and
     * applies styles
     * for boundaries and labels and then returns the initialized JMapPane or null
     * if an error occurs.
     */
    public JMapPane createMapPane() {
        try {
            // Load shapefile
            File shapeFile = new File(SHAPE_FILE_PATH);
            FileDataStore store = FileDataStoreFinder.getDataStore(shapeFile);
            var featureSource = store.getFeatureSource();

            // create MapContent to hold the layers
            MapContent mapContent = new MapContent();
            mapContent.setTitle("Canada Electoral Districts - 2021");

            // create and tehn style the boundary layer
            Style boundaryStyle = createBoundaryStyle();
            FeatureLayer boundaryLayer = new FeatureLayer(featureSource, boundaryStyle);
            mapContent.addLayer(boundaryLayer);

            // creates and  tehen style the label layer
            Style labelStyle = createLabelStyle("ED_NAMEE");
            FeatureLayer labelLayer = new FeatureLayer(featureSource, labelStyle);
            mapContent.addLayer(labelLayer);

            // Map display panel is the GeoTools component which renders the map
            return new JMapPane(mapContent);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,
                    "Error loading shapefile: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: Creates and returns a style for rendering boundaries with a black
     * outline
     * and light gray fill.
     */
    private Style createBoundaryStyle() {
        StyleBuilder styleBuilder = new StyleBuilder();
        // makes a balck outlien and width of 1
        Stroke stroke = styleBuilder.createStroke(java.awt.Color.BLACK, 1.0);
        // make it light gray with 30% opacity
        Fill fill = styleBuilder.createFill(java.awt.Color.LIGHT_GRAY, 0.3);
        PolygonSymbolizer polygonSymbolizer = styleBuilder.createPolygonSymbolizer(stroke, fill);
        return styleBuilder.createStyle(polygonSymbolizer);
    }

    /*
     * MODIFIES: this
     * REQUIRES: labelAttribute is the name of an attribute in the shapefile
     * EFFECTS: create teh style for the constituency labels and returns them
     */
    private Style createLabelStyle(String labelName) {
        StyleBuilder styleBuilder = new StyleBuilder();
        // create font and add it to the stylebuilder for the text label
        // creates a halo for the textSymbolizer to help with readability
        TextSymbolizer textSymbolizer = styleBuilder.createTextSymbolizer(java.awt.Color.BLACK,
                styleBuilder.createFont("Arial", false, true, 12), labelName);
        textSymbolizer.setHalo(styleBuilder.createHalo(java.awt.Color.WHITE, 1.0));
        return styleBuilder.createStyle(textSymbolizer);
    }
}
