package ui;

import java.util.Scanner;

import model.Election;
import model.ElectionRunner;

// represents the menu for running the election and viewing election results
public class RunElectionMenu {
    private Election currElection;        // current election being worked on
    private Scanner input;                // user input scanner

    /*
     * EFFECTS: initializes the RunElectionMenu with the current election and user input
     */
    public RunElectionMenu(Election currElection, Scanner input) {
        this.currElection = currElection;
        this.input = input;
    }

    /*
    * EFFECTS: displays the "Run Election Menu" options and prints formatted results from the list
    */
    public void displayRunElectionMenu() {
        boolean keepGoing = true;
    
        while (keepGoing) {
            ElectionRunner electionRunner = new ElectionRunner(currElection);
            electionRunner.runElection();
    
            System.out.println("\u001B[32m═════════════════════════════════════════════\u001B[0m");
    
            System.out.println("\n\u001B[34m╔════════════════════════════════════════════╗");
            System.out.println("║              ELECTION RESULTS              ║");
            System.out.println("╚════════════════════════════════════════════╝\u001B[0m");
    
            // Print the results in a table format
            printTableRow("Election Name", currElection.getElectionName());
            printTableRow("Winning Party", currElection.winningPartyGetter());
            printTableRow("Political Parties", currElection.getUnIndexedListPoliticalPartyNames().toString());
            printTableRow("Constituencies", currElection.getUnIndexedListConstituenciesNames().toString());
            printTableRow("Candidates", currElection.getUnIndexedListCandidateNames().toString());
            printTableRow("Total Votes Cast", Integer.toString(currElection.getTotalElectionVR()));
    
            System.out.println("\u001B[32m═════════════════════════════════════════════\u001B[0m");
    
            System.out.println("\n        b -> go back to the previous menu");
            System.out.println("\u001B[32m═════════════════════════════════════════════\u001B[0m");
    
            String userInput = input.nextLine().toLowerCase().trim();
            if (userInput.equals("b")) {
                keepGoing = false;
            }
        }
    }

    private void printTableRow(String col1, String col2) {
        System.out.printf("\u001B[36m%-30s | %-50s\u001B[0m%n", col1, col2);
    }

}
