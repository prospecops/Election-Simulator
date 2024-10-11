package ui;

import java.util.Scanner;

import model.Election;

public class VotingMenu {
    private Election currElection;
    private Scanner input;

    public  VotingMenu(Election currElection, Scanner input) {
        this.currElection = currElection;
        this.input = input;
    }

    // Displays the "Configure Constituencies Menu" options
    public Integer displayVotingMenu() {
        boolean keepGoing = true;

        while (keepGoing) {
            System.out.println("\nPlease enter the amount of votes to add to candidate ");
            System.out.println("\tb -> go back to the previous menu");

            String userInput = input.nextLine().trim();

            if (userInput.equals("b")) {
                keepGoing = false; // Exit the menu
            } else {
                return processMenuInput(userInput);
            }
        } 
        return null;
    }

    // Processes the user's input for the "Configure Constituencies Menu"
    public Integer processMenuInput(String userInput) {
        return currElection.checkValidVotesReceivedQuantity(userInput);
    }


}
