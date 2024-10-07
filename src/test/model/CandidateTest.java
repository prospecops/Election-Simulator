package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CandidateTest {
    private Candidate testCandidate;

    @BeforeEach
    void runBefore(){
        testCandidate = new Candidate("Paul Ratchford");
    }

    @Test
    void testConstructor(){
        assertEquals(testCandidate.getCandidateName(), "Paul Ratchford");
        assertEquals(testCandidate.getCandidatePoliticalParty(), null);
        assertEquals(testCandidate.getTotalCandidateVR(), 0);
        assertEquals(testCandidate.getCandidateWinningStatus(), null);
    }
}
