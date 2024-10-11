package ui;

import model.Election;
import model.ElectionSimulation;

import java.util.Scanner;

// represents the main application for the MapleVotes election simulator
public class ElectionApp {
    private Election currElection;                     // the current election being worked on
    private Scanner input;                             // user input scanner
    private ElectionSimulationMenu electionSimulationMenu; // handles menu for election simulation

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
            mainMenu();
            String userInput = input.nextLine().toLowerCase().trim();
    
            if (userInput.equalsIgnoreCase("q")) {
                System.out.println("\nGoodbye!");
                keepGoing = false;
            } else {
                processUserInput(userInput);
            }
        }
    }

    /*
     * EFFECTS: displays the main menu options
     */
    private void mainMenu() {
        System.out.println("\nMain Menu, Please select from the following options:");
        System.out.println("\ts -> enter s to create a new election simulation " 
                +  "(you will lose all your existing elections)");
        System.out.println("\tv -> enter v to view the elections menu in the simulator");
        System.out.println("\tq -> enter q to quit the simulator");
    }

    /*
     * EFFECTS: processes the user input for main menu and calls appropriate methods
     */
    private void processUserInput(String command) {
        if (command.equals("s")) {
            electionSimulationMenu.createElectionSimulation();
        } else if (command.equals("v")) {
            electionSimulationMenuMenu();
        } else {
            System.out.println("Selection not valid...");
        }
    }

    /*
     * EFFECTS: handles the election simulation menu and processes user input
     */
    private void electionSimulationMenuMenu() {
        boolean keepGoing = true;

        while (keepGoing) {
            electionSimulationMenuOptions();
            String userInput = input.nextLine().toLowerCase().trim();

            if (userInput.equalsIgnoreCase("b")) {
                keepGoing = false;
            } else {
                processElectionSimulationMenuInput(userInput);
            }
        }
    }

    /*
     * EFFECTS: displays the election simulation menu options
     */
    private void electionSimulationMenuOptions() {
        System.out.println("\nElection Menu, Please select from the following options:");
        System.out.println("\tn -> create and add a new election to the simulator");
        System.out.println("\tl -> list all elections in the simulator");
        System.out.println("\tr -> remove an election");
        System.out.println("\tc -> configure an election");
        System.out.println("\tb -> go back to the main menu");
    }

    /*
     * EFFECTS: processes user input for the election simulation menu
     */
    private void processElectionSimulationMenuInput(String userInput) {
        if (userInput.equals("n")) {
            electionSimulationMenu.createElection();
        } else if (userInput.equals("l")) {
            electionSimulationMenu.viewElections();
        } else if (userInput.equals("c")) {
            configureElectionMenu();
        } else if (userInput.equals("r")) {
            electionSimulationMenu.removeElection();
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
     * EFFECTS: displays configuration options for the selected election
     */
    private void configureElectionMenuOptions() {
        System.out.println("\n You are at the Election Configuration menu for: " + currElection.getElectionName());
        System.out.println("\tc -> configure the constituencies");
        System.out.println("\tp -> configure the Political Parties");
        System.out.println("\tca -> configure candidates");
        System.out.println("\tr -> run election");
        System.out.println("\tb -> go back to the previous menu");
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

    /*
     * EFFECTS: displays a welcome message
     */
    private void welcomeMessage() {
        System.out.println("\nWelcome, to MapleVotes election simulator!");
    }
}
