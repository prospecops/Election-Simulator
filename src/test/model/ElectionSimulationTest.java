package model;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.ArrayList;

public class ElectionSimulationTest {
    private ElectionSimulation testElectionSimulation;
    private List<Election> testElectionsList;
    private Election testElection1;
    private Election testElection2;


    @BeforeEach
    public void runBefore(){
        ElectionSimulation.resetInstance();
        testElectionSimulation = ElectionSimulation.getInstance("Liberal Party Simulation");
        testElectionsList = new ArrayList<>();
        testElection1 = new Election("Election1");
        testElection2 = new Election("Election2");
    }

    @Test
    public void testConstructor(){
        // testElectionSimulation = ElectionSimulation.getInstance("Liberal Party Simulation");

        assertEquals(testElectionSimulation.getSimulationName(), "Liberal Party Simulation");
        assertEquals(testElectionSimulation.getListElections(), testElectionsList);
    }

    @Test
    public void testGetListElectionNames(){
        List<String> electionNames = new ArrayList<>();

        assertEquals(testElectionSimulation.getListElectionsNames(), electionNames);

        testElectionSimulation.addElection(testElection1);
        electionNames.add("0 - Election1");
        assertEquals(testElectionSimulation.getListElectionsNames(), electionNames);

        testElectionSimulation.addElection(testElection2);
        electionNames.add("1 - Election2");
        assertEquals(testElectionSimulation.getListElectionsNames(), electionNames);

    }
    @Test
    public void testGetInstance(){
        ElectionSimulation newElectionSimulationInstance = ElectionSimulation.getInstance("Conservative Party Simulation");
        assertEquals(testElectionSimulation, newElectionSimulationInstance);
        assertEquals(newElectionSimulationInstance.getSimulationName(), "Liberal Party Simulation");
    }

    @Test
    public void testAddElection(){
        assertEquals(testElectionSimulation.getListElections(), testElectionsList);
        testElectionSimulation.addElection(testElection1);
        testElectionsList.add(testElection1);
        assertEquals(testElectionSimulation.getListElections(), testElectionsList);
        testElectionSimulation.addElection(testElection2);
        testElectionsList.add(testElection2);
        assertEquals(testElectionSimulation.getListElections(), testElectionsList);
    }


    @Test
    public void testRemoveElection(){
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

    @Test
    public void testGetElectionByIndex(){
        testElectionSimulation.addElection(testElection1);
        assertEquals(testElectionSimulation.getElectionByIndex("0"), testElection1);
        testElectionSimulation.addElection(testElection2);
        assertEquals(testElectionSimulation.getElectionByIndex("0"), testElection1);
        assertEquals(testElectionSimulation.getElectionByIndex("1"), testElection2);
    }

    @Test
    public void testResetInstance(){
        assertEquals(testElectionSimulation.getSimulationName(), "Liberal Party Simulation");
        assertNotNull(testElectionSimulation.getSimulationInstance());

        //reset instance
        testElectionSimulation.resetInstance();
        assertNotNull(testElectionSimulation);
        assertNull(testElectionSimulation.getSimulationInstance());
        assertEquals(testElectionSimulation.getSimulationName(), "Liberal Party Simulation");


        // create new instance of simulation, original instance of simualtion name field is unchanged
        ElectionSimulation testElectionSimulation2 = ElectionSimulation.getInstance("Conservative Party Simulation");
        assertEquals(testElectionSimulation.getSimulationInstance(), testElectionSimulation2.getSimulationInstance());
        assertNotEquals(testElectionSimulation, testElectionSimulation2);
        assertEquals(testElectionSimulation.getSimulationName(), "Liberal Party Simulation");
        assertEquals(testElectionSimulation2.getSimulationName(), "Conservative Party Simulation");


        // since the testElectionSimulation2 instance already exists, the testElectionSimulation object is passed a reference to its electionSimulation
        testElectionSimulation = ElectionSimulation.getInstance("NDP");
        
        assertEquals(testElectionSimulation.getSimulationName(), "Conservative Party Simulation");
        assertEquals(testElectionSimulation2.getSimulationName(), "Conservative Party Simulation");
        assertEquals(testElectionSimulation, testElectionSimulation2);

        //Both objects have their electionSimulation field reset, however they continue to refer to their old name.
        testElectionSimulation.resetInstance();
        assertEquals(testElectionSimulation.getSimulationName(), "Conservative Party Simulation");
        assertEquals(testElectionSimulation2.getSimulationName(), "Conservative Party Simulation");
        assertNull(testElectionSimulation.getSimulationInstance());
        assertNull(testElectionSimulation2.getSimulationInstance());
        assertEquals(testElectionSimulation, testElectionSimulation2);

    }

}
