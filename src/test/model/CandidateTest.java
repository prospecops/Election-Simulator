package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class CandidateTest {
    private Candidate testCandidate;

    @BeforeEach
    void runBefore(){
        testCandidate = new Candidate("Paul Ratchford");
    }

    @Test
    void testConstructor(){
        assertEquals(testCandidate.getCandidateName(), "Paul Ratchford");
    }
}
