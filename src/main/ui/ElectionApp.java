package ui;

import model.Election;
import model.ElectionSimulation;

import java.util.Scanner;

public class ElectionApp {
    private ElectionSimulation electionSimulation;
    // private Election election;
    private Scanner input;


    public ElectionApp(){
        runElection();
    }

    private void runElection() {
        boolean keepGoing = true;
        init();

        if (electionSimulation.getSimulationInstance() == null){
            welcomeMessage();
            createElectionSimulation();
        }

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


    // EFFECTS: displays menu of options to user
    private void mainMenu() {
        System.out.println("\nElection simulator Menu, please select from the following options:");
        System.out.println("\ts -> enter s to create a new election simulation (you will lose all your existing elections)");
        System.out.println("\te -> enter e to view the elections menu in the simulator: " + electionSimulation.getSimulationName());
        // System.out.println("\tn -> enter n to create and add a new election to the simulator: " + electionSimulation.getSimulationName());
        // System.out.println("\tv -> enter v to view the list of elections added to the simulator: " + electionSimulation.getSimulationName());
        System.out.println("\tq -> enter q to quit the simulator : " + electionSimulation.getSimulationName());
    }
        
    // MODIFIES: this
    // EFFECTS: processes user command
    private void processUserInput(String command) {
        if (command.equals("s")) {
            createElectionSimulation();
        } else if (command.equals("e")){
            electionMenu();
        }
        else {
            System.out.println("Selection not valid...");
        }
    }

        
    // MODIFIES: this
    // EFFECTS: display election menu for viewing and manipulating elections
    private void electionMenu() {
        boolean keepGoing = true;
        
        while (keepGoing) {
            System.out.println("\nElection Menu, please select from the following options:");
            System.out.println("\tn -> create and add a new election to the simulator: " + electionSimulation.getSimulationName());
            System.out.println("\tl -> list all elections in the simulator");
            System.out.println("\tr -> remove an election");
            System.out.println("\tb -> go back to the main menu");

            String userInput = input.nextLine();

            if (userInput.equals("n")) {
                createElection(); 
            } else if (userInput.equals("l")) {
                viewElections();
            } else if (userInput.equals("r")) {
                removeElection();
            } else {
                System.out.println("Selection not valid...");
            }
        }
    }




    // MODIFIES: this
    // EFFECTS: create an election simulation
    private void createElectionSimulation() {
        System.out.print("Enter name of your simulation (e.g. Canada 2025): ");
        String electionSimulationName = input.nextLine();
        electionSimulation = ElectionSimulation.getInstance(electionSimulationName);
        System.out.println("You have named your simulation: " + electionSimulation.getSimulationName());
    }

    // MODIFIES: this
    // EFFECTS: create an election simulation
    private void createElection() {
        // if (electionSimulation.getSimulationInstance().equals(null)){
        //     System.out.println("You need to ");
        // }
        System.out.print("Enter name of election scenario to add to election simulation (e.g. NDP Winning): ");
        String electionName = input.nextLine();
        Election election = new Election(electionName);
        electionSimulation.addElection(election);
        System.out.println("You have named your election scenario: " + election.getElectionName() + " and added it to the election simulation " + electionSimulation.getSimulationName());
    }

    private void removeElection(){
        System.out.print("Enter  number of election scenario to remove from election simulation (e.g. NDP Winning): ");
        String electionIndex = input.nextLine();
        Election electionToRemove = electionSimulation.getElectionByIndex(Integer.valueOf(electionIndex));
        electionSimulation.removeElection(electionToRemove);

        System.out.println("The election: " + electionToRemove.getElectionName() + " has been removed from the simulation, please see your updated list of elections below ");
        System.out.println(electionSimulation.getListElectionsNames());
    }

    private void viewElections(){

        System.out.println(electionSimulation.getListElectionsNames());
    }



    // MODIFIES: this
    // EFFECTS: initializes accounts
    private void init() {
        input = new Scanner(System.in);
    }

    private void welcomeMessage(){
        System.out.println("\nWelcome, to MapleVotes election simulator!");
    }

}
