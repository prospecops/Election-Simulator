
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Candidate;
import model.Constituency;
import model.PoliticalParty;

public class PoliticalPartyTest {
    private PoliticalParty testPoliticalParty;
    private List<Candidate> testListPartyCandidates;
    private Constituency testConstituency1;
    private Constituency testConstituency2;

     @BeforeEach
    void runBefore() {
        testPoliticalParty = new PoliticalParty("Conservative");
        testListPartyCandidates = new ArrayList<>();
        testConstituency1 = new Constituency("Point Grey");
        testConstituency2 = new Constituency("Kitsilano");
    }

    @Test
    void testConstructor() {
        assertEquals("Conservative", testPoliticalParty.getPoliticalPartyName());
        assertEquals(testListPartyCandidates, testPoliticalParty.getListPartyCandidates());
        assertEquals(0, testPoliticalParty.getNumWinningCandidates());
        assertEquals(0, testPoliticalParty.getTotalPartyVR());
        assertEquals(0, testPoliticalParty.getTotalPartyCV());
    }

    @Test
    void testAddWinningConstituency() {
        testPoliticalParty.addWinningConstituency(testConstituency1);
        testPoliticalParty.addWinningConstituency(testConstituency2);

        testPoliticalParty.setNumWinningCandidates();
        assertEquals(2, testPoliticalParty.getNumWinningCandidates());
    }

    @Test
    void testSetNumWinningCandidates() {
        assertEquals(0, testPoliticalParty.getNumWinningCandidates());

        testPoliticalParty.addWinningConstituency(testConstituency1);
        testPoliticalParty.setNumWinningCandidates();
        assertEquals(1, testPoliticalParty.getNumWinningCandidates());

        testPoliticalParty.addWinningConstituency(testConstituency2);
        testPoliticalParty.setNumWinningCandidates();
        assertEquals(2, testPoliticalParty.getNumWinningCandidates());
    }

    @Test
    void testGetTotalPartyVR() {
        assertEquals(0, testPoliticalParty.getTotalPartyVR());
    }

    @Test
    void testGetTotalPartyCV() {
        assertEquals(0, testPoliticalParty.getTotalPartyCV());
    }

    @Test
    void testGetListPartyCandidates() {
        assertTrue(testPoliticalParty.getListPartyCandidates().isEmpty());
    }

}
