package ui;

import model.Election;
import model.ElectionSimulation;

import java.util.Scanner;

// represents the main application for the MapleVotes election simulator
// source - code structure to scan user input and display menus attributed to TellerExample provided with phase1.
public class ElectionApp {
    private Election currElection;                              // the current election being worked on
    private Scanner input;                                      // user input scanner
    private ElectionSimulationMenu electionSimulationMenu;      // handles menu for election simulation
    
    /*
    * EFFECTS: creates a new election app and runs the election simulation
    */
    public ElectionApp() {
        runElection();
    }
    
    /*
    * MODIFIES: this
    * EFFECTS: initializes the app and runs the main election simulation loop
    */
    private void runElection() {
        boolean keepGoing = true;
        init();
        welcomeMessage();
        
        electionSimulationMenu = new ElectionSimulationMenu(ElectionSimulation.getSimulationInstance(), input);
        
        while (keepGoing) {
            displayElectionSimulationMenu();
            String userInput = input.nextLine().toLowerCase().trim();
    
            if (userInput.equalsIgnoreCase("2")) {
                System.out.println("\nGoodbye!");
                keepGoing = false;
            } else {
                processUserInput(userInput);
            }
        }
    }
    
    /*
    * EFFECTS: displays a welcome message
    */
    private void welcomeMessage() {
        System.out.println("\nWelcome, to MapleVotes election simulator!");
    }

    /*
     * EFFECTS: displays the election simulation menu options
     */
    private void displayElectionSimulationMenu() {
        System.out.println("\n\u001B[34m╔════════════════════════════════════════════════╗");
        System.out.println("║            \u001B[1mElection Simulation Menu\u001B[0m\u001B[34m            ║");
        System.out.println("╚════════════════════════════════════════════════╝\u001B[0m");
        
        System.out.println("\nPlease select from the following options:");
        System.out.println("  \u001B[33m[0]\u001B[0m -> Restart the simulator (your data will be lost)");
        System.out.println("  \u001B[33m[1]\u001B[0m -> Enter the simulator");
        System.out.println("  \u001B[33m[2]\u001B[0m -> Quit the simulator");
        
        System.out.print("\n\u001B[36mEnter your choice:\u001B[0m ");
        
        String choice = input.nextLine().toLowerCase().trim();
        
        System.out.println("\n\u001B[32m═══════════════════════════════════════════════════\u001B[0m");
    
        processUserInput(choice);
    }
    

    /*
     * EFFECTS: processes the user input for election simulation menu and calls appropriate methods
     */
    private void processUserInput(String command) {
        if (command.equals("0")) {
            ElectionSimulation.resetInstance();  // Clear the current state
            electionSimulationMenu.createElectionSimulation();  // Create new simulation
            displayElectionSimulationMenu();  // Restart the main menu
        } else if (command.equals("1")) {
            mainMenu();
            displayElectionSimulationMenu();
        } else {
            System.out.println("Selection not valid...");
            displayElectionSimulationMenu();  // Restart the main menu

        }
    }


    /*
    * EFFECTS: handles the election simulation menu and processes user input
    */
    private void mainMenu() {
        boolean keepGoing = true;

        while (keepGoing) {
            displayMainMenuOptions();

            System.out.print("\n\u001B[36mEnter your choice:\u001B[0m ");
            String userInput = input.nextLine().toLowerCase().trim();

            System.out.println("\n\u001B[32m═══════════════════════════════════════════════════\u001B[0m");

            if (userInput.equalsIgnoreCase("6")) {
                keepGoing = false;
            } else {
                processElectionSimulationMenuInput(userInput);
            }
        }
    }


    /*
    * EFFECTS: displays the election simulation menu options in two columns
    */
    private void displayMainMenuOptions() {
        System.out.println("\n\u001B[34m╔════════════════════════════════════════════════╗");
        System.out.println("║                \u001B[1mMAIN MENU\u001B[0m\u001B[34m                       ║");
        System.out.println("╚════════════════════════════════════════════════╝\u001B[0m");

        System.out.println("\nPlease select from the following options:");

        // Use two-column formatting for better alignment
        System.out.printf(
                "  \u001B[33m[0]\u001B[0m -> Create and add a new election     "
                + "\u001B[33m[4]\u001B[0m -> Save the simulation\n"
        );
        System.out.printf(
                "  \u001B[33m[1]\u001B[0m -> List all elections                "
                + "\u001B[33m[5]\u001B[0m -> Load the simulation from file\n"
        );
        System.out.printf(
                "  \u001B[33m[2]\u001B[0m -> Remove an election                "
                + "\u001B[33m[6]\u001B[0m -> Go back to Election Simulation Menu\n"
        );
        System.out.printf("  \u001B[33m[3]\u001B[0m -> Configure an election\n");

        System.out.println("\n\u001B[32m═══════════════════════════════════════════════════\u001B[0m");
    }


    

    /*
     * EFFECTS: processes user input for the election simulation menu
     */
    private void processElectionSimulationMenuInput(String userInput) {
        if (userInput.equals("0")) {
            electionSimulationMenu.createElection();
        } else if (userInput.equals("1")) {
            electionSimulationMenu.viewElections();
        } else if (userInput.equals("3")) {
            configureElectionMenu();
        } else if (userInput.equals("2")) {
            electionSimulationMenu.removeElection();
        } else if (userInput.equals("4")) {
            electionSimulationMenu.saveElectionSimulation();
        } else if (userInput.equals("5")) {
            electionSimulationMenu.loadElectionSimulation();
        } else {
            System.out.println("Selection not valid...");
        }
    }

    /*
     * EFFECTS: handles configuring the selected election from the menu
     */
    private void configureElectionMenu() {
        boolean keepGoing = true;
        boolean keepGoingMore = false;

        while (keepGoing) {
            currElection = electionSimulationMenu.selectElection();

            if (currElection == null) {
                System.out.println("Invalid election selected, please try again.");
                keepGoing = false;
            } else {
                keepGoing = false;
                keepGoingMore = true;
            }
        }

        while (keepGoingMore) {
            configureElectionMenuOptions();
            String userInput = input.nextLine();
            if (userInput.equalsIgnoreCase("b")) {
                keepGoingMore = false;
            } else {
                processConfigureElectionMenuInput(userInput);
            }
        }
    }

    /*
    * EFFECTS: displays configuration options for the selected election with a header and subheader
    */
    private void configureElectionMenuOptions() {
        System.out.println("\n\u001B[34m╔════════════════════════════════════════════════╗");
        System.out.println("║            \u001B[1mELECTION CONFIGURATION MENU\u001B[0m\u001B[34m         ║");
        System.out.println("╚════════════════════════════════════════════════╝\u001B[0m");

        System.out.printf("\n\u001B[36mCurrent Election: %s\u001B[0m\n", currElection.getElectionName());

        System.out.printf(
                "  \u001B[33m[c]\u001B[0m  -> Configure Constituencies    " 
                + "\u001B[33m[ca]\u001B[0m -> Configure Candidates\n"
        );
        System.out.printf(
                "  \u001B[33m[p]\u001B[0m  -> Configure Political Parties " 
                + "\u001B[33m[r]\u001B[0m  -> Run Election\n"
        );

        System.out.println("  \u001B[33m[b]\u001B[0m  -> Go back to the previous menu");
    }




    /*
     * EFFECTS: processes the user's input for configuring the election
     */
    private void processConfigureElectionMenuInput(String userInput) {
        if (userInput.equals("c")) {
            configureConstituenciesMenu();
        } else if (userInput.equals("p")) {
            configurePoliticalPartiesMenu();
        } else if (userInput.equals("ca")) {
            configureCandidatesMenu();
        } else if (userInput.equals("r")) {
            runElectionMenu();
        } else {
            System.out.println("Selection not valid...");
        }
    }

    /*
     * EFFECTS: handles configuring constituencies for the election 
     */
    private void configureConstituenciesMenu() {
        ConstituencyMenu constituencyMenu = new ConstituencyMenu(currElection, input);
        constituencyMenu.displayConfigureConstituenciesMenu();
    }

    /*
     * EFFECTS: handles configuring political parties for the election
     */
    private void configurePoliticalPartiesMenu() {
        PoliticalPartyMenu politicalPartyMenu = new PoliticalPartyMenu(currElection, input);
        politicalPartyMenu.displayConfigurePoliticalPartiesMenu();
    }
        
    /*
     * EFFECTS: handles configuring candidates for the election
     */
    private void configureCandidatesMenu() {
        CandidateMenu candidateMenu = new CandidateMenu(currElection, input);
        candidateMenu.displayConfigureCandidatesMenu();
    }
    
    /*
     * EFFECTS: runs the election from the menu
     */
    private void runElectionMenu() {
        RunElectionMenu runElectionMenu = new RunElectionMenu(currElection, input);
        runElectionMenu.displayRunElectionMenu();
    }

    /*
     * EFFECTS: initializes input scanner
     */
    private void init() {
        input = new Scanner(System.in);
    }
}
