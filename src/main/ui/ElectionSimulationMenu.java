package ui;

import model.Election;
import model.ElectionSimulation;

import java.util.Scanner;

// represents the menu for handling election simulations including creating, viewing,
// removing elections and selecting an election for configuration
public class ElectionSimulationMenu {
    private ElectionSimulation electionSimulation;      // the current election simulation
    private Scanner input;                              // user input scanner
    
    /*
     * EFFECTS: initializes the election simulation menu, if no simulation exists, creates one
     */
    public ElectionSimulationMenu(ElectionSimulation electionSimulation, Scanner input) {
        this.input = input;
        
        if (ElectionSimulation.getSimulationInstance() == null) {
            createElectionSimulation();
        } else {
            this.electionSimulation = electionSimulation;
        }
    }
    
    /*
     * MODIFIES: this
     * EFFECTS: creates a new election simulation and assigns a name
     */
    public void createElectionSimulation() {
        ElectionSimulation.resetInstance();
        System.out.print("Enter name of your simulation (e.g. Canada 2025): ");
        String electionSimulationName = input.nextLine();
        electionSimulation = ElectionSimulation.getInstance(electionSimulationName);
        System.out.println("You have named your simulation: " + electionSimulation.getSimulationName());
    }

    /*
     * EFFECTS: displays the list of elections in the current simulation
     */
    public void viewElections() {
        System.out.println(electionSimulation.getListElectionsNames());
    }

    /*
     * MODIFIES: this
     * EFFECTS: creates and adds a new election to the simulation with a user-provided name
     */
    public void createElection() {
        System.out.print("Enter name of election scenario to add to election simulation (e.g. NDP Winning): ");
        String electionName = input.nextLine();
        Election election = new Election(electionName);
        electionSimulation.addElection(election);
        System.out.println("You have named your election scenario: " + election.getElectionName() 
                + " and added it to the election simulation " + electionSimulation.getSimulationName());
        System.out.println("Please see the updated list of election scenarios:");
        System.out.println(electionSimulation.getListElectionsNames());
    }

    /*
     * MODIFIES: this
     * EFFECTS: removes an election from the simulation by index
     */
    public void removeElection() {
        System.out.println("Enter number of election scenario to remove from simulation (e.g. NDP Winning): ");
        System.out.println(electionSimulation.getListElectionsNames());
        String electionIndex = input.nextLine();
        Election electionToRemove = electionSimulation.getElectionByIndex(electionIndex);

        if (electionToRemove == null) {
            System.out.println("Invalid selection, please enter a number corresponding to an election scenario");
        } else {
            electionSimulation.removeElection(electionToRemove);
            System.out.println("The election: " + electionToRemove.getElectionName() 
                    + " has been removed from the simulation, please see your updated list of elections below:");
            System.out.println(electionSimulation.getListElectionsNames());
        }
    }

    /*
     * EFFECTS: selects and returns an election based on user input from the list
     */
    public Election selectElection() {
        System.out.println("Enter the number of the election to configure from the list below:");
        System.out.println(electionSimulation.getListElectionsNames());
        String userInput = input.nextLine();
        return electionSimulation.getElectionByIndex(userInput);
    }
}
