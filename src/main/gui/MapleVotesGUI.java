package gui;

import org.geotools.swing.JMapPane;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;

public class MapleVotesGUI extends JFrame{
    private JPanel mapPanel;
    private SimulatorControls simulatorControls;

    public MapleVotesGUI () {
        setTitle("Maple Votes");
        setSize(1200, 800);
        // setExtendedState(JFrame.MAXIMIZED_BOTH);

        setLayout(new BorderLayout());

        mapPanel = new JPanel();
        mapPanel.setLayout(new BorderLayout());
        
        // adds mapPanel to mainframe
        add(mapPanel, BorderLayout.CENTER);

        //add simulator panel to mainframe
        simulatorControls = new SimulatorControls();
        add(simulatorControls, BorderLayout.NORTH);


        // create JMapPane and then adds it to center of MapPanel
        MapDisplay mapDisplay = new MapDisplay();
        mapPanel.add(mapDisplay, BorderLayout.CENTER);
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
