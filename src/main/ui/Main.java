package ui;

import gui.MapleVotesGUI;

// represents the start of the MapleVotes election simulator application
public class Main {
    
    /*
     * EFFECTS: starts the election application
     */
    public static void main(String[] args) {
        // new ElectionApp();
        new MapleVotesGUI();
        // SwingUtilities.invokeLater(CanadaMapGUI::new);
    }
}
