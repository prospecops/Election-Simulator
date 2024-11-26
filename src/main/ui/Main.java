package ui;

import ui.gui.MapleVotesGUI;

// represents the start of the MapleVotes election simulator application
public class Main {
    
    /*
     * EFFECTS: starts the election application
     */
    public static void main(String[] args) {
        new MapleVotesGUI();
        new ElectionApp();
    }
}
