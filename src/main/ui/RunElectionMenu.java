package ui;

import java.util.Scanner;

import model.Election;
import model.ElectionRunner;

public class RunElectionMenu {
    private Election currElection;
    private Scanner input;


    public RunElectionMenu(Election currElection, Scanner input) {
        this.currElection = currElection;
        this.input = input;
    }

    // Displays the "Configure Constituencies Menu" options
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

    // Processes the user's input for the "Configure Constituencies Menu"
    private void processMenuInput(String userInput) {
        if (userInput.equals("r")) {
            runElection();
        } else {
            System.out.println("Selection not valid...");
        }
    }


        // MODIFIES: this
    // EFFECTS: adds a constituency to the current election
    public void runElection() {
        ElectionRunner electionRunner = new ElectionRunner(currElection);
        electionRunner.runElection();
        boolean keepGoing = true;

        while (keepGoing) {
            System.out.println("\nView Results Menu, Please select from the following options:");
            System.out.println("\tv -> view the election results");
            System.out.println("\tvp -> view the political parties results");
            System.out.println("\tvc -> view the constituency results");
            System.out.println("\tvca -> view the candidate results");
            System.out.println("\tb -> go back to the election menu");

            String userInput = input.nextLine().toLowerCase().trim();

            if (userInput.equals("b")) {
                keepGoing = false; // Exit the menu
            } else {
                processViewResultsMenuInput(userInput);
            }
        }
    }
    // Processes the user's input for the "Configure Constituencies Menu"
    private void processViewResultsMenuInput(String userInput) {
        if (userInput.equals("v")) {
            System.out.println(currElection.getElectionResults());;
        } else {
            System.out.println("Selection not valid...");
        }
    }
}