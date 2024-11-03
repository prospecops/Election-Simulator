package gui;

import javax.swing.*;

import org.geotools.swing.JMapPane;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

public class MapUIControls {
    private JLabel statusLabel;
    private JToolBar toolbar;
    private JTextField searchField;

    public MapUIControls() {
        // Initialize toolbar
        toolbar = new JToolBar();
        toolbar.add(new JButton("Zoom In"));
        toolbar.add(new JButton("Zoom Out"));
        toolbar.add(new JButton("Pan"));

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

    // Method to set up a listener for coordinates on the map pane
    public void setupCoordinateListener(JMapPane mapPane) {
        mapPane.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                Point point = e.getPoint();
                statusLabel.setText("Coordinates: " + point.getX() + ", " + point.getY());
            }
        });
    }
}
