package model;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;
import java.util.ArrayList;

public class ElectionSimulationTest {
    private ElectionSimulation testElectionSimulation;
    private List<Election> testElectionsList;
    private Election testElection1;
    private Election testElection2;


    @BeforeEach
    void runBefore(){
        testElectionSimulation = ElectionSimulation.getInstance("Liberal Party Simulation");
        testElectionsList = new ArrayList<>();
        testElection1 = new Election("Election1");
        testElection2 = new Election("Election2");
    }

    @Test
    void testConstructor(){
        assertEquals(testElectionSimulation.getSimulationName(), "Liberal Party Simulations");
        assertEquals(testElectionSimulation.getListElections(), testElectionsList);
    }

    @Test
    void testGetInstance(){
        ElectionSimulation newElectionSimulationInstance = ElectionSimulation.getInstance("Conservative Party Simulation");
        assertEquals(testElectionSimulation, newElectionSimulationInstance);
        assertEquals(newElectionSimulationInstance.getSimulationName(), "Liberal Party Simulation");
    }

    @Test
    void testAddElection(){
        assertEquals(testElectionSimulation.getListElections(), testElection1);
        testElectionSimulation.addElection(testElection1);
        testElectionsList.add(testElection1);
        assertEquals(testElectionSimulation.getListElections(), testElectionsList);
        testElectionSimulation.addElection(testElection2);
        testElectionsList.add(testElection2);
        assertEquals(testElectionSimulation.getListElections(), testElectionsList);
    }


    @Test
    void testRemoveElection(){
        testElectionSimulation.addElection(testElection1);
        testElectionSimulation.addElection(testElection2);
        testElectionsList.add(testElection1);
        testElectionsList.add(testElection2);
        assertEquals(testElectionSimulation.getListElections(), testElectionsList);
        testElectionSimulation.removeElection(testElection1);
        testElectionsList.remove(testElection1);
        assertEquals(testElectionSimulation.getListElections(), testElectionsList);
        testElectionSimulation.removeElection(testElection2);
        testElectionsList.remove(testElection2);
        assertEquals(testElectionSimulation.getListElections(), testElectionsList);
    }


}
