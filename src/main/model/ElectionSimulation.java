package model;

import java.util.List;
import java.util.ArrayList;

// Represents all elections that have been generated for a simulation.
public class ElectionSimulation {
    private List<Election> listElections;                   // list of all elections created
    private String simulationName;                          // the simulation name
    private static ElectionSimulation electionSimulation;   // instance of the simulation

    /*
     * REQUIRES: simulationName has non-zero length
     * EFFECTS: listElections is an empty list
     */
    private ElectionSimulation(String simulationName){
        this.simulationName = simulationName;
        listElections = new ArrayList<>();

    }

    /*
     * REQUIRES: simulationName has non-zero length
     * MODIFIES: this
     * EFFECTS: creates instance of electionSimulation if it's not instantiated before returning it
     */
    public static synchronized ElectionSimulation getInstance(String simulationName){
        // TODO: Initialization logic goes here
        return null;
    }

    /*
     * REQUIRES: election is not null
     * MODIFIES: this
     * EFFECTS: adds election to the electionSimulation
     */
    public void addElection(Election election){
        // TODO: Initialization logic goes here
    }

    /*
     * REQUIRES: listElections contains election
     * MODIFIES: this
     * EFFECTS: removes election from listElections
     */
    public void removeElection(Election election){
        // TODO: Initialization logic goes here
    }

    // getters
    public String getSimulationName(){
        return simulationName;
    }

    public List<Election> getListElections(){
        // TODO: Initialization logic goes here
        return null;
    }
}
