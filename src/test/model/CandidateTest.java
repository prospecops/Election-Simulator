package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;



import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CandidateTest {
    private Candidate testCandidate1;
    private PoliticalParty testPoliticalParty1;
    private Constituency testConstituency1;

    @BeforeEach
    void runBefore(){
        testPoliticalParty1 = new PoliticalParty("Liberal");
        testConstituency1 = new Constituency("UBC");

        testCandidate1 = new Candidate("Paul Ratchford", testPoliticalParty1, testConstituency1);
    }

    @Test
    void testConstructor(){
        assertEquals(testCandidate1.getCandidateName(), "Paul Ratchford");
        assertEquals(testCandidate1.getCandidatePoliticalParty(), null);
        assertEquals(testCandidate1.getTotalCandidateVR(), 0);
        assertEquals(testCandidate1.getCandidateWinningStatus(), null);
    }

    @Test
    void testSetTotalCandidateVR(){
        assertEquals(testCandidate1.getTotalCandidateVR(), 0);

        assertFalse(testCandidate1.setTotalCandidateVR(""));
        assertEquals(testCandidate1.getTotalCandidateVR(), 0);

        assertFalse(testCandidate1.setTotalCandidateVR("abc"));
        assertEquals(testCandidate1.getTotalCandidateVR(), 0);

        assertFalse(testCandidate1.setTotalCandidateVR("1bc"));
        assertEquals(testCandidate1.getTotalCandidateVR(), 0);
        
        assertFalse(testCandidate1.setTotalCandidateVR("b1c"));
        assertEquals(testCandidate1.getTotalCandidateVR(), 0);

        assertFalse(testCandidate1.setTotalCandidateVR("bc1"));
        assertEquals(testCandidate1.getTotalCandidateVR(), 0);

        assertTrue(testCandidate1.setTotalCandidateVR("1"));
        assertEquals(testCandidate1.getTotalCandidateVR(), 1);
        
        assertTrue(testCandidate1.setTotalCandidateVR("0"));
        assertEquals(testCandidate1.getTotalCandidateVR(), 0);
        
        assertTrue(testCandidate1.setTotalCandidateVR("500"));
        assertEquals(testCandidate1.getTotalCandidateVR(), 500);

    }
}
