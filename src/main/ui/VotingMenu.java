package ui;

import java.util.Scanner;

import model.Election;

// represents the menu for adding votes to a candidate in the current election
public class VotingMenu {
    private Election currElection;        // current election being worked on
    private Scanner input;                // user input scanner

    /*
     * EFFECTS: initializes the VotingMenu with the current election and user input
     */
    public VotingMenu(Election currElection, Scanner input) {
        this.currElection = currElection;
        this.input = input;
    }

    /*
     * EFFECTS: displays the voting menu, prompts the user to enter the number of votes to add to a candidate,
     * and returns the number of votes if valid or null if the user chooses to go back
     */
    public Integer displayVotingMenu() {
        boolean keepGoing = true;

        while (keepGoing) {
            System.out.println("\nPlease enter the amount of votes to add to candidate ");
            System.out.println("  \u001B[33m[b]\u001B[0m -> Go back to the previous menu");

            String userInput = input.nextLine().trim();

            if (userInput.equals("b")) {
                keepGoing = false; // Exit the menu
            } else {
                return processMenuInput(userInput);
            }
        } 
        return null;
    }

    /*
     * EFFECTS: processes the user's input and returns the valid number of votes or null if invalid
     */
    public Integer processMenuInput(String userInput) {
        return currElection.checkValidVotesReceivedQuantity(userInput);
    }
}
