package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class ElectionSimulationTest {
    private ElectionSimulation testElectionSimulation;

    @BeforeEach
    void runBefore(){
        testElectionSimulation = new ElectionSimulation("Liberal Party Simulations");
    }

    @Test
    void testConstructor(){
        assertEquals(testElectionSimulation.getSimulationName(), "Liberal Party Simulations");
    }

}
