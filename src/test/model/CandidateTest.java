package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class CandidateTest {
    private Candidate testCandidate1;
    private Candidate testCandidate2;
    private Candidate testCandidate3;

    private PoliticalParty testPoliticalParty1;
    private PoliticalParty testPoliticalParty2;
    private Constituency testConstituency1;

    @BeforeEach
    void runBefore() {         
        testPoliticalParty1 = new PoliticalParty("Liberal");
        testPoliticalParty2 = new PoliticalParty("NDP");
        testConstituency1 = new Constituency("UBC");
    
        testCandidate1 = new Candidate("Paul Ratchford", testPoliticalParty1, testConstituency1);
        testCandidate2 = new Candidate("New Candidate", testPoliticalParty2, testConstituency1);
        testCandidate3 = new Candidate("Singh", testPoliticalParty1, testConstituency1, 0, "Not Winner");
    }

    @Test
    void testConstructor() {
        assertEquals(testCandidate1.getCandidateName(), "Paul Ratchford");
        assertEquals(testCandidate1.getCandidatePoliticalParty(), testPoliticalParty1);
        assertEquals(testCandidate1.getTotalCandidateVR(), 0);
        assertEquals(testCandidate1.getCandidateWinningStatus(), "Not Winner");
        assertEquals(testCandidate1.getCandidateConstituency(), testConstituency1);

        assertEquals(testCandidate3.getCandidateName(), "Singh");
        assertEquals(testCandidate3.getCandidatePoliticalParty(), testPoliticalParty1);
        assertEquals(testCandidate3.getTotalCandidateVR(), 0);
        assertEquals(testCandidate3.getCandidateWinningStatus(), "Not Winner");
        assertEquals(testCandidate3.getCandidateConstituency(), testConstituency1);
    }

    @Test
    void testSetTotalCandidateVR() {
        assertEquals(0, testCandidate1.getTotalCandidateVR());

        assertFalse(testCandidate1.setTotalCandidateVR(""));
        assertEquals(0, testCandidate1.getTotalCandidateVR());

        assertFalse(testCandidate1.setTotalCandidateVR("abc"));
        assertEquals(0, testCandidate1.getTotalCandidateVR());

        assertFalse(testCandidate1.setTotalCandidateVR("1bc"));
        assertEquals(0, testCandidate1.getTotalCandidateVR());

        assertFalse(testCandidate1.setTotalCandidateVR("b1c"));
        assertEquals(0, testCandidate1.getTotalCandidateVR());

        assertFalse(testCandidate1.setTotalCandidateVR("bc1"));
        assertEquals(0, testCandidate1.getTotalCandidateVR());

        assertTrue(testCandidate1.setTotalCandidateVR("1"));
        assertEquals(1, testCandidate1.getTotalCandidateVR());
        
        assertTrue(testCandidate1.setTotalCandidateVR("0"));
        assertEquals(0, testCandidate1.getTotalCandidateVR());
        
        assertTrue(testCandidate1.setTotalCandidateVR("500"));
        assertEquals(500, testCandidate1.getTotalCandidateVR());

        assertFalse(testCandidate1.setTotalCandidateVR("-100"));
        assertEquals(500, testCandidate1.getTotalCandidateVR());

        assertTrue(testCandidate1.setTotalCandidateVR(Integer.toString(Integer.MAX_VALUE)));
        assertEquals(Integer.MAX_VALUE, testCandidate1.getTotalCandidateVR());

        assertFalse(testCandidate1.setTotalCandidateVR(Long.toString((long) Integer.MAX_VALUE + 1)));
        assertEquals(Integer.MAX_VALUE, testCandidate1.getTotalCandidateVR());
    }

    @Test 
    void setElectionWinner() {
        testCandidate1.setElectionWinner();
        assertEquals(testCandidate1.getCandidateWinningStatus(), "Winner");
        testCandidate1.setElectionNotWinner();
        assertEquals(testCandidate1.getCandidateWinningStatus(), "Not Winner");
    }


    @Test
    void testGetCandidateInfo() {
        String expectedInfo = "Candidate info:\n"
                + "Candidate name: Paul Ratchford\n"
                + "Candidate Political party: Liberal\n"
                + "Candidate constituency: UBC\n"
                + "Candidate votes received: 0\n"
                + "Candidate winning status: Not Winner";
    
        assertEquals(expectedInfo, testCandidate1.getCandidateInfo());
    
        testCandidate1.setTotalCandidateVR(100);
        String updatedInfo = "Candidate info:\n"
                + "Candidate name: Paul Ratchford\n"
                + "Candidate Political party: Liberal\n"
                + "Candidate constituency: UBC\n"
                + "Candidate votes received: 100\n"
                + "Candidate winning status: Not Winner";
    
        assertEquals(updatedInfo, testCandidate1.getCandidateInfo());
    }
    

    @Test
    void testCheckPartyPresenseInConstituency() {
        assertFalse(testCandidate1.checkPartyPresenseInConstituency());

        testConstituency1.addPoliticalPartyToConstituencyHelper(testCandidate1);

        assertTrue(testCandidate1.checkPartyPresenseInConstituency());

        assertFalse(testCandidate2.checkPartyPresenseInConstituency());

        testConstituency1.addPoliticalPartyToConstituencyHelper(testCandidate2);

        assertTrue(testCandidate2.checkPartyPresenseInConstituency());
    }
}
