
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
        assertEquals("Conservative", testPolit