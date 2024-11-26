package ui.gui;

import javax.swing.JFrame;
import javax.swing.JPanel;

import model.Event;
import model.EventLog;

import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

// represents the main GUI Application for the MapleVotes election simulator
public class MapleVotesGUI extends JFrame {
    private JPanel mapPanel;                        // panel to hold map
    private SimulatorControls simulatorControls;    // handles the simulation instance

    /*
     * EFFECTS: creates a new mainFrame with MapPanel and simulator Controls
     */
    public MapleVotesGUI() {
        setTitle("Maple Votes");
        setSize(1200, 800);

        // this makes the application centered when starting
        setLocationRelativeTo(null);

        // this makes the application open at maximum size
        // setExtendedState(JFrame.MAXIMIZED_BOTH);

        //sets layout of the mainframe
        setLayout(new BorderLayout());

        // creates the map panel
        mapPanel = new JPanel();

        // sets the map panels layout as the border layout
        mapPanel.setLayout(new BorderLayout());

        // adds mapPanel to centre mainframe
        add(mapPanel, BorderLayout.CENTER);

        simulatorControls = new SimulatorControls();

        //intitializes simulator controls and adds on top side of main frame
        add(simulatorControls, BorderLayout.NORTH);

        // initializes the mapDisplay and adds it to centre of MapPanel
        MapDisplay mapDisplay = new MapDisplay();
        mapPanel.add(mapDisplay, BorderLayout.CENTER);

        // closes the application when the close button is pressed
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // makes the application visible
        setVisible(true);

        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                for (Event next: EventLog.getInstance()) {
                    System.out.println("\n" + next.toString() + "\n");
                }
            }
        });
    }
}
