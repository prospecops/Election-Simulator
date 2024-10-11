package ui;

import model.Election;
import model.ElectionSimulation;

import java.util.Scanner;

public class ElectionApp {
    private Election currElection;
    private Scanner input;
    private ElectionSimulationMenu electionSimulationMenu;

    public ElectionApp() {
        runElection();
    }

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
    

    private void mainMenu() {
        System.out.println("\nMain Menu, Please select from the following options:");
        System.out.println("\ts -> enter s to create a new election simulation " 
                +  "(you will lose all your existing elections)");
        System.out.println("\tv -> enter v to view the elections menu in the simulator");
        System.out.println("\tq -> enter q to quit the simulator");
    }

    private void processUserInput(String command) {
        if (command.equals("s")) {
            electionSimulationMenu.createElectionSimulation();
        } else if (command.equals("v")) {
            electionSimulationMenuMenu();
        } else {
            System.out.println("Selection not valid...");
        }
    }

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

    private void electionSimulationMenuOptions() {
        System.out.println("\nElection Menu, Please select from the following options:");
        System.out.println("\tn -> create and add a new election to the simulator");
        System.out.println("\tl -> list all elections in the simulator");
        System.out.println("\tr -> remove an election");
        System.out.println("\tc -> configure an election");
        System.out.println("\tb -> go back to the main menu");
    }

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

    private void configureElectionMenuOptions() {
        System.out.println("\n You are at the Election Configuration menu for: " + currElection.getElectionName());
        System.out.println("\tc -> configure the constituencies");
        System.out.println("\tp -> configure the Political Parties");
        System.out.println("\tca -> configure candidates");
        System.out.println("\tr -> run election");
        System.out.println("\tb -> go back to the previous menu");
    }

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

    private void configureConstituenciesMenu() {
        ConstituencyMenu constituencyMenu = new ConstituencyMenu(currElection, input);
        constituencyMenu.displayConfigureConstituenciesMenu();
    }

    private void configurePoliticalPartiesMenu() {
        PoliticalPartyMenu politicalPartyMenu = new PoliticalPartyMenu(currElection, input);
        politicalPartyMenu.displayConfigurePoliticalPartiesMenu();
    }
        
    private void configureCandidatesMenu() {
        CandidateMenu candidateMenu = new CandidateMenu(currElection, input);
        candidateMenu.displayConfigureCandidatesMenu();
    }
    
    private void runElectionMenu() {
        RunElectionMenu runElectionMenu = new RunElectionMenu(currElection, input);
        runElectionMenu.displayRunElectionMenu();
    }


    private void init() {
        input = new Scanner(System.in);
    }

    private void welcomeMessage() {
        System.out.println("\nWelcome, to MapleVotes election simulator!");
    }
    
}
