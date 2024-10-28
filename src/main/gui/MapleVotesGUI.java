package gui;

import org.geotools.api.data.FileDataStore;
import org.geotools.api.data.FileDataStoreFinder;
import org.geotools.api.style.Style;
import org.geotools.map.FeatureLayer;
import org.geotools.map.MapContent;
import org.geotools.styling.SLD;
import org.geotools.swing.JMapFrame;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import java.io.File;

public class MapleVotesGUI extends JFrame{

    public MapleVotesGUI () {
        setTitle("Maple Votes");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        displayShapeFile();
    }

    public void displayShapeFile() {
        try {
            File shapeFile = new File("data/geospatial/FED_CA_2021_EN/FED_CA_2021_EN.SHP");

            FileDataStore store = FileDataStoreFinder.getDataStore(shapeFile);
            var featureSource = store.getFeatureSource();

            // Create a MapContent object to hold the layers
            MapContent map = new MapContent();
            map.setTitle("Canada Electoral Districts - 2021");


            Style style = SLD.createSimpleStyle(featureSource.getSchema());

            // Style style = SLD.createSimpleStyle(featureSource.getSchema());
            FeatureLayer layer = new FeatureLayer(featureSource, style);
            map.addLayer(layer);

            JMapFrame mapFrame = new JMapFrame(map);
            mapFrame.enableToolBar(true);
            mapFrame.enableStatusBar(true);  // Show status bar
            mapFrame.setVisible(true);
            
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error loading shapefile: " + e.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

}
