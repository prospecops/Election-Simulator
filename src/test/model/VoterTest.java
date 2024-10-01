package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class VoterTest {
    private Voter testVoter;

    @BeforeEach
    void runBefore(){
        testVoter = new Voter("Bob");
    }

    @Test
    void testConstructor(){
        assertEquals(testVoter.getVoterName(), "Bob");
    }
}
