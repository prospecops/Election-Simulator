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

    


    // /*
    //  * EFFECTS: processes the user's input for the "Run Election Menu"
    //  */
    // private void processMenuInput(String userInput) {
    //     if (userInput.equals("r")) {
    //         ElectionRunner electionRunner = new ElectionRunner(currElection);
    //         electionRunner.runElection();
    //         System.out.println(currElection.getElectionResults());
    //         // runElection();
    //     // }else if (userInput.equals("v")) {
    //     } else {
    //         System.out.println("Selection not valid...");
    //     }
    // }

    // /*
    //  * MODIFIES: this
    //  * EFFECTS: runs the election and displays a "View Results Menu" afterward
    //  */
    // public void runElection() {
    //     ElectionRunner electionRunner = new ElectionRunner(currElection);
    //     electionRunner.runElection();
    //     boolean keepGoing = true;

    //     while (keepGoing) {
    //         System.out.println("\nView Results Mevnu, Please select from the following options:");
    //         System.out.println("\tv -> view the election results");
    //         System.out.println("\tb -> go back to the election menu");

    //         String userInput = input.nextLine().toLowerCase().trim();

    //         if (userInput.equals("b")) {
    //             keepGoing = false; // Exit the menu
    //         } else {
    //             processViewResultsMenuInput(userInput);
    //         }
    //     }
    // }
    
    // /*
    //  * EFFECTS: processes the user's input for the "View Results Menu"
    //  */
    // private void processViewResultsMenuInput(String userInput) {
    //     if (userInput.equals("v")) {
    //         System.out.println(currElection.getElectionResults());
    //     } else {
    //         System.out.println("Selection not valid...");
    //     }
    // }
}
