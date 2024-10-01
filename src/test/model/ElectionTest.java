package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ElectionTest {
    private Election testElection;

    @BeforeEach
    void setUp(){
        testElection = new Election("Canada 2025");
    }

    @Test
    void testConstructor(){
        assertEquals(testElection.getElectionName(), "Canada 2025");
    }

}
