package ui;

import model.PoliticalParty;
import model.Election;

import java.util.Scanner;

// represents the menu for handling political parties, allowing the user to add, view,
// and select political parties for the current election
public class PoliticalPartyMenu {
    private Scanner input;                        // user input scanner
    private Election currElection;                // current election being worked on

    /*
     * EFFECTS: initializes the PoliticalPartyMenu with the current election and user input
     */
    public PoliticalPartyMenu(Election currElection, Scanner input) {
        this.currElection = currElection;
        this.input = input;
    }

    /*
    * EFFECTS: displays the "Configure Political Parties Menu" options and processes user input
    */
    public void displayConfigurePoliticalPartiesMenu() {
        boolean keepGoing = true;

        
        while (keepGoing) {
            System.out.println("\n\u001B[34m╔════════════════════════════════════════════════╗");
            System.out.println("║      \u001B[1mCONFIGURE POLITICAL PARTIES MENU\u001B[0m\u001B[34m          ║");
            System.out.println("╚════════════════════════════════════════════════╝\u001B[0m");
            System.out.println("\nPlease select from the following options:");
            System.out.println("  \u001B[33m[a]\u001B[0m -> Add a political party");
            System.out.println("  \u001B[33m[v]\u001B[0m -> View the political parties");
            System.out.println("  \u001B[33m[b]\u001B[0m -> Go back to the previous menu");

            String userInput = input.nextLine().toLowerCase().trim();
            if (userInput.equals("b")) {
                keepGoing = false;
            } else {
                processMenuInput(userInput);
            }
        }
    }

    /*
     * EFFECTS: processes the user's input for the "Configure Political Parties Menu"
     */
    private void processMenuInput(String userInput) {
        if (userInput.equals("a")) {
            addPoliticalParty();
        } else if (userInput.equals("v")) {
            viewPoliticalParties();
        } else {
            System.out.println("Selection not valid...");
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds a political party to the current election
     */
    public void addPoliticalParty() {
        boolean keepGoing = true;

        while (keepGoing) {
            System.out.println("\nEnter the name of the Political Party you would like to create for election " 
                    + currElection.getElectionName());
            System.out.println("  \u001B[33m[b]\u001B[0m -> Go back to the previous menu");

            String userInput = input.nextLine().trim();

            if (userInput.equalsIgnoreCase("b")) {
                keepGoing = false;
            } else {
                PoliticalParty newPoliticalParty = new PoliticalParty(userInput);

                if (currElection.addPoliticalParty(newPoliticalParty)) {
                    System.out.println("You have created Political Party " + newPoliticalParty.getPoliticalPartyName() 
                            + " and added it to the election " + currElection.getElectionName());
                    keepGoing = false;
                } else {
                    System.out.println("The Political Party " + newPoliticalParty.getPoliticalPartyName() 
                            + " already exists in " + currElection.getElectionName());
                }
            }

            System.out.println(currElection.getListPoliticalPartyNames());
        }
    }

    /*
     * EFFECTS: displays the list of political parties in the current election
     */
    public void viewPoliticalParties() {
        System.out.println(currElection.getListPoliticalPartyNames());
    }

    /*
     * MODIFIES: this
     * EFFECTS: selects a political party based on user input from the list of parties
     */
    public PoliticalParty selectPoliticalParty() {
        boolean keepGoing = true;
        PoliticalParty politicalPartyByIndex = null;
        String userInput;

        while (keepGoing) {
            System.out.println("\nEnter the number corresponding to the Political Party for this candidate " 
                    + currElection.getElectionName());
            System.out.println("  \u001B[33m[b]\u001B[0m -> Go back to the previous menu");

            System.out.println(currElection.getListPoliticalPartyNames());

            userInput = input.nextLine().trim();

            if (userInput.equalsIgnoreCase("b")) {
                return null;
            }

            politicalPartyByIndex = currElection.getPoliticalPartyByIndex(userInput);

            if (politicalPartyByIndex == null) {
                System.out.println("Incorrect index entered for political party");
            } else {
                keepGoing = false;
            }
        }

        return politicalPartyByIndex;
    }
}
