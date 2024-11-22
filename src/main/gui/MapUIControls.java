package gui;

import javax.swing.*;
import org.geotools.geometry.jts.ReferencedEnvelope;
import org.geotools.map.MapViewport;
import org.geotools.swing.JMapPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Represents the user interface controls for interacting with the map, and a toolbar with zooming.
// referenced geotools mapviewport https://docs.geotools.org/stable/javadocs/org/geotools/map/MapViewport.html
public class MapUIControls {
    private JToolBar toolbar;
    private JButton zoomInButton;
    private JButton zoomOutButton;

    /*
     * EFFECTS: Constructs the MapUIControls, initializes the toolbar and has the
     * zooming capabilites
     */
    public MapUIControls() {
        // Initialize toolbar
        toolbar = new JToolBar();

        // Initialize Zoom In and Zoom Out buttons
        zoomInButton = new JButton("Zoom In");
        zoomOutButton = new JButton("Zoom Out");

        // Add buttons to the toolbar
        toolbar.add(zoomInButton);
        toolbar.add(zoomOutButton);
    }

    /*
     * EFFECTS: Returns the toolbar containing the zoom controls.
     */
    public JToolBar getToolbar() {
        return toolbar;
    }

    /*
     * MODIFIES: this
     * EFFECTS: Creates an action listener to zoom in or zoom out up click of the
     * zoom button, by adjusting hte
     * viewport.
     */
    public void setupZoomControls(JMapPane mapPane) {
        // Add ActionListener for the Zoom In button
        zoomInButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Zoom In button clicked");
                // Zoom in (reduce bounds by 20%)
                zoom(mapPane, 0.8);
            }
        });

        // Add ActionListener for the Zoom Out button
        zoomOutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.println("Zoom Out button clicked");
                // Zoom out (increase bounds by 20%)
                zoom(mapPane, 1.2);
            }
        });
    }

    /*
     * MODIFIES: mapPane
     * EFFECTS: adjusts the map viewport bounds to zoom in or out based on the
     * scaleFactor.
     * if there is a scaleFactor < 1.0 zooms in and reduces bound, and > 1.0 zooms
     * out which increases bounds.
     * The ReferencedEnvelope represents the geographic bounds of the map in its
     * coordinate reference system,
     * what part of the map is visible in the viewport
     * The method calculates new bounds by scaling the current bounds and applies
     * them to the viewport.
     */
    private void zoom(JMapPane mapPane, double scaleFactor) {
        // Retrieve the map viewport, which controls the visible area of the map
        MapViewport viewport = mapPane.getMapContent().getViewport();

        // Get the current geographic bounds of the visible area in the map's coordinate
        // system
        ReferencedEnvelope bounds = viewport.getBounds();

        if (bounds != null) {
            // The width and height of the current bounds in the coordinate reference system
            double width = bounds.getWidth();
            double height = bounds.getHeight();

            // calculates the new width and height by applying the scale factor
            double newWidth = width * scaleFactor;
            double newHeight = height * scaleFactor;

            // Calculate the change (delta) in width and height to center the zoom operation
            double deltaX = (newWidth - width) / 2;
            double deltaY = (newHeight - height) / 2;

            // since the map is based off a coordinate reference system, we can create the
            // new bounds in a referncedenvelope and use the original coordiante refernce
            // system when doing so
            ReferencedEnvelope newBounds = new ReferencedEnvelope(bounds.getMinX() - deltaX, bounds.getMaxX() + deltaX,
                    bounds.getMinY() - deltaY, bounds.getMaxY() + deltaY, bounds.getCoordinateReferenceSystem());

            // now set the viewport with the new bounds
            viewport.setBounds(newBounds);

            // amke sure that the the viewport's screen area matches the mapPane's visible
            // rectangle
            viewport.setScreenArea(mapPane.getVisibleRect());

            // call teh setter to set the map display with the new bounds
            mapPane.setDisplayArea(newBounds);

            // call repaint since we have now changed the viewing of the map, so it will
            // redraw it
            mapPane.repaint();
        }
    }

}
