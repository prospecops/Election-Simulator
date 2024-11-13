package gui;

import javax.swing.*;
import org.geotools.geometry.jts.ReferencedEnvelope;
import org.geotools.map.MapViewport;
import org.geotools.swing.JMapPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MapUIControls {
    private JLabel statusLabel;
    private JToolBar toolbar;
    private JTextField searchField;
    private JButton zoomInButton;
    private JButton zoomOutButton;

    public MapUIControls() {
        // Initialize toolbar
        toolbar = new JToolBar();

        // Initialize Zoom In and Zoom Out buttons
        zoomInButton = new JButton("Zoom In");
        zoomOutButton = new JButton("Zoom Out");

        // Add buttons to the toolbar
        toolbar.add(zoomInButton);
        toolbar.add(zoomOutButton);

        // Initialize status label for the status bar
        statusLabel = new JLabel("Status: Ready");

        // Initialize search field
        searchField = new JTextField("Search location...");
        toolbar.add(searchField);
        toolbar.add(new JButton("Search"));
    }

    // Method to retrieve the toolbar
    public JToolBar getToolbar() {
        return toolbar;
    }

    // Method to retrieve the status label
    public JLabel getStatusLabel() {
        return statusLabel;
    }

    // Method to set up zoom controls on mapPane
    public void setupZoomControls(JMapPane mapPane) {
        zoomInButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Zoom In button clicked");
                zoom(mapPane, 0.8); // Zoom in (reduce bounds by 20%)
            }
        });

        zoomOutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Zoom Out button clicked");
                zoom(mapPane, 1.2); // Zoom out (increase bounds by 20%)
            }
        });
    }

// Helper method to zoom the mapPane by adjusting viewport bounds
private void zoom(JMapPane mapPane, double scaleFactor) {
    MapViewport viewport = mapPane.getMapContent().getViewport();
    ReferencedEnvelope bounds = viewport.getBounds();

    if (bounds != null) {
        // Calculate new bounds by scaling the current bounds
        double width = bounds.getWidth();
        double height = bounds.getHeight();
        double newWidth = width * scaleFactor;
        double newHeight = height * scaleFactor;

        double deltaX = (newWidth - width) / 2;
        double deltaY = (newHeight - height) / 2;

        ReferencedEnvelope newBounds = new ReferencedEnvelope(
            bounds.getMinX() - deltaX,
            bounds.getMaxX() + deltaX,
            bounds.getMinY() - deltaY,
            bounds.getMaxY() + deltaY,
            bounds.getCoordinateReferenceSystem()
        );

        // Update the viewport bounds
        viewport.setBounds(newBounds);

        // Center the viewport
        viewport.setScreenArea(mapPane.getVisibleRect());
        mapPane.setDisplayArea(newBounds);

        // Force a refresh of the map display
        mapPane.repaint();
    }
}

}
