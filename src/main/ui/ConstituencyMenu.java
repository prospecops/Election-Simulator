package ui;

import model.Constituency;
import model.Election;

import java.util.Scanner;

public class ConstituencyMenu {
    private Election currElection;
    private Scanner input;

    public ConstituencyMenu(Election currElection, Scanner input) {
        this.currElection = currElection;
        this.input = input;
    }

    // Displays the "Configure Constituencies Menu" options
    public void displayConfigureConstituenciesMenu() {
        boolean keepGoing = true;

        while (keepGoing) {
            System.out.println("\nConfigure Constituencies Menu, Please select from the following options:");
            System.out.println("\ta -> add a constituency");
            System.out.println("\tv -> view the constituencies");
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
        if (userInput.equals("a")) {
            addConstituency();
        } else if (userInput.equals("v")) {
            viewConstituencies();
        } else {
            System.out.println("Selection not valid...");
        }
    }
    

    // MODIFIES: this
    // EFFECTS: adds a constituency to the current election
    public void addConstituency() {
        boolean keepGoing = true;

        while (keepGoing) {
            System.out.println("\nEnter the name of the constituency you would like to create for election " 
                    + currElection.getElectionName());
            System.out.println("\tb -> go back to the election menu");
            String userInput = input.nextLine().trim();

            if (userInput.equalsIgnoreCase("b")) {
                keepGoing = false;
            } else {
                Constituency newConstituency = new Constituency(userInput);

                if (currElection.addConstituency(newConstituency)) {
                    System.out.println("You have created constituency " + newConstituency.getConstituencieName() 
                            + " and added it to the election " + currElection.getElectionName());
                    keepGoing = false;
                } else {
                    System.out.println("The constituency " + newConstituency.getConstituencieName() 
                            + " already exists in " + currElection.getElectionName());
                }
            }

            System.out.println(currElection.getListConstituenciesNames());
        }
    }

    // EFFECTS: displays the list of constituencies in the current election
    public void viewConstituencies() {
        System.out.println(currElection.getListConstituenciesNames());
    }

    // MODIFIES: this
    // EFFECTS: selects a constituency based on user input
    public Constituency selectConstituency() {
        boolean keepGoing = true;
        Constituency constituencyByIndex = null;
        String userInput;

        while (keepGoing) {
            System.out.println("\tb -> go back to the election menu");
            System.out.println("\tEnter the number corresponding to the Constituency for this candidate " 
                    + currElection.getElectionName());
            System.out.println(currElection.getListConstituenciesNames());

            userInput = input.nextLine().trim();

            if (userInput.equalsIgnoreCase("b")) {
                return null;
            }

            constituencyByIndex = currElection.getConstituencyByIndex(userInput);

            if (constituencyByIndex == null) {
                System.out.println("Incorrect index entered for constituency");
            } else {
                keepGoing = false;
            }
        }

        return constituencyByIndex;
    }
}
