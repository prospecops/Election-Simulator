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
     * EFFECTS: displays the "Run Election Menu" options and processes user input
     */
    public void displayRunElectionMenu() {
        boolean keepGoing = true;

        while (keepGoing) {
            System.out.println("\nRun Election Menu, Please select from the following options:");
            System.out.println("\tr -> run the election");
            System.out.println("\tb -> go back to the previous menu");

            String userInput = input.nextLine().toLowerCase().trim();

            if (userInput.equals("b")) {
                keepGoing = false; // Exit the menu
            } else {
                processMenuInput(userInput);
            }
        }
    }

    /*
     * EFFECTS: processes the user's input for the "Run Election Menu"
     */
    private void processMenuInput(String userInput) {
        if (userInput.equals("r")) {
            runElection();
        } else {
            System.out.println("Selection not valid...");
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: runs the election and displays a "View Results Menu" afterward
     */
    public void runElection() {
        ElectionRunner electionRunner = new ElectionRunner(currElection);
        electionRunner.runElection();
        boolean keepGoing = true;

        while (keepGoing) {
            System.out.println("\nView Results Menu, Please select from the following options:");
            System.out.println("\tv -> view the election results");
            System.out.println("\tb -> go back to the election menu");

            String userInput = input.nextLine().toLowerCase().trim();

            if (userInput.equals("b")) {
                keepGoing = false; // Exit the menu
            } else {
                processViewResultsMenuInput(userInput);
            }
        }
    }
    
    /*
     * EFFECTS: processes the user's input for the "View Results Menu"
     */
    private void processViewResultsMenuInput(String userInput) {
        if (userInput.equals("v")) {
            System.out.println(currElection.getElectionResults());
        } else {
            System.out.println("Selection not valid...");
        }
    }
}
