package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.ArrayList;


public class PoliticalPartyTest {
    private PoliticalParty testPoliticalParty1;
    private PoliticalParty testPoliticalParty2;
    private List<Candidate> testListPartyCandidates;
    private Constituency testConstituency1;
    private Constituency testConstituency2;
    private Candidate testCandidate1;


    @BeforeEach
    void runBefore() {
        testPoliticalParty1 = new PoliticalParty("Conservative");
        testPoliticalParty2 = new PoliticalParty("NDP", 0, 0);
        testListPartyCandidates = new ArrayList<>();
        testConstituency1 = new Constituency("Point Grey");
        testConstituency2 = new Constituency("Kitsilano");

        testCandidate1 = new Candidate("Trudeau", testPoliticalParty1, testConstituency1);
    }

    @Test
    void testConstructor() {
        assertEquals("Conservative", testPoliticalParty1.getPoliticalPartyName());
        assertEquals(testListPartyCandidates, testPoliticalParty1.getListPartyCandidates());
        assertEquals(0, testPoliticalParty1.getNumWinningCandidates());
        assertEquals(0, testPoliticalParty1.getTotalPartyVR());

        assertEquals("NDP", testPoliticalParty2.getPoliticalPartyName());
        assertEquals(testListPartyCandidates, testPoliticalParty2.getListPartyCandidates());
        assertEquals(0, testPoliticalParty2.getNumWinningCandidates());
        assertEquals(0, testPoliticalParty2.getTotalPartyVR());

    }

    @Test
    void testAddWinningConstituency() {
        testPoliticalParty1.addWinningConstituency(testConstituency1);
        testPoliticalParty1.addWinningConstituency(testConstituency2);

        testPoliticalParty1.setNumWinningCandidates();
        assertEquals(2, testPoliticalParty1.getNumWinningCandidates());
        testPoliticalParty1.clearConstituencysWon();
        testPoliticalParty1.setNumWinningCandidates();
        assertEquals(0, testPoliticalParty1.getNumWinningCandidates());
    }

    @Test
    void testGeneralRunner() {
        assertEquals(0, testPoliticalParty1.getNumWinningCandidates());

        testPoliticalParty1.addWinningConstituency(testConstituency1);
        testPoliticalParty1.setNumWinningCandidates();
        assertEquals(1, testPoliticalParty1.getNumWinningCandidates());

        testPoliticalParty1.addWinningConstituency(testConstituency2);
        testPoliticalParty1.setNumWinningCandidates();
        assertEquals(2, testPoliticalParty1.getNumWinningCandidates());

        testPoliticalParty1.setNumWinningCandidates(0);
        assertEquals(0, testPoliticalParty1.getNumWinningCandidates());

        testPoliticalParty1.addCandidateToParty(testCandidate1);
        assertTrue(testPoliticalParty1.getListPartyCandidates().contains(testCandidate1));

        testPoliticalParty1.increaseTotalPartyVR(10);
        assertEquals(10, testPoliticalParty1.getTotalPartyVR());

    }

    @Test
    void testGetTotalPartyVR() {
        assertEquals(0, testPoliticalParty1.getTotalPartyVR());
    }

    @Test
    void testGetListPartyCandidates() {
        assertTrue(testPoliticalParty1.getListPartyCandidates().isEmpty());
    }

}
