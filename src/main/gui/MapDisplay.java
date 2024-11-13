package gui;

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

public class MapDisplay extends JPanel {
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
            mapPane.setCursorTool(new PanTool());  // Enable panning by default
            mapUIControls.setupZoomControls(mapPane);
            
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

            // Create and style the boundary layer
            Style boundaryStyle = createBoundaryStyle();
            FeatureLayer boundaryLayer = new FeatureLayer(featureSource, boundaryStyle);
            mapContent.addLayer(boundaryLayer);

            // Create and style the label layer
            Style labelStyle = createLabelStyle("ED_NAMEE");
            FeatureLayer labelLayer = new FeatureLayer(featureSource, labelStyle);
            mapContent.addLayer(labelLayer);

            // Map display panel, GeoTools component responsible for rendering the map
            return new JMapPane(mapContent);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,
                "Error loading shapefile: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
            return null;  // Return null if an error occurs
        }
    }

    private Style createBoundaryStyle() {
        StyleBuilder styleBuilder = new StyleBuilder();
        Stroke stroke = styleBuilder.createStroke(java.awt.Color.BLACK, 1.0);  // Black outline with width 1
        Fill fill = styleBuilder.createFill(java.awt.Color.LIGHT_GRAY, 0.3);   // Light gray with 30% opacity
        PolygonSymbolizer polygonSymbolizer = styleBuilder.createPolygonSymbolizer(stroke, fill);
        return styleBuilder.createStyle(polygonSymbolizer);
    }

    private Style createLabelStyle(String labelAttribute) {
        StyleBuilder styleBuilder = new StyleBuilder();
        TextSymbolizer textSymbolizer = styleBuilder.createTextSymbolizer(
            java.awt.Color.BLACK,                           // Text color
            styleBuilder.createFont("Arial", false, true, 12), // Font properties
            labelAttribute                                  // Attribute name for the label (e.g., "ED_NAMEE")
        );
        textSymbolizer.setHalo(styleBuilder.createHalo(java.awt.Color.WHITE, 1.0));  // Halo for readability
        return styleBuilder.createStyle(textSymbolizer);
    }
}
