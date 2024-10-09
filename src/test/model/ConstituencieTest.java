package model;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class ConstituencieTest {

    private List<Candidate> listConstituencyCandidates;

    private Candidate testCandidate1;
    private Candidate testCandidate2;
    private Candidate testCandidate3;

    private PoliticalParty testPoliticalParty1;
    private PoliticalParty testPoliticalParty2;
    private PoliticalParty testPoliticalParty3;

    private Constituency testConstituency1;
    private Constituency testConstituency2;
    private Constituency testConstituency3;


    @BeforeEach
    void runBefore(){
        testPoliticalParty1 = new PoliticalParty("NDP");
        testPoliticalParty2 = new PoliticalParty("Conservative");
        testPoliticalParty3 = new PoliticalParty("Liberal");
        
        testConstituency1 = new Constituency("Point Grey");
        testConstituency2 = new Constituency("Kistillano");
        testConstituency3 = new Constituency("UBC");

        testCandidate1 = new Candidate("Paul Ratchford", testPoliticalParty1, testConstituency1);
        testCandidate2 = new Candidate("Justin Trudeau", testPoliticalParty2, testConstituency2);
        testCandidate3 = new Candidate("Pierre poilievere", testPoliticalParty3, testConstituency3);
        listConstituencyCandidates = new ArrayList<>();
    }

    @Test
    void testConstructor(){
        assertEquals(testConstituency1.getConstituencieName(), "Point Grey");
        assertEquals(testConstituency1.getConstituencyCandidates(), listConstituencyCandidates);
        assertNull(testConstituency1.getConstituencyWinner());
    }

    @Test
    void testAddCandidateConstituency(){
        assertEquals(testConstituency1.getConstituencyCandidates(), listConstituencyCandidates);

        testConstituency1.addCandidateConstituency(testCandidate1);
        listConstituencyCandidates.add(testCandidate1);
        assertEquals(testConstituency1.getConstituencyCandidates(), listConstituencyCandidates);

        testConstituency1.addCandidateConstituency(testCandidate2);
        testConstituency1.addCandidateConstituency(testCandidate3);
        listConstituencyCandidates.add(testCandidate2);
        listConstituencyCandidates.add(testCandidate3);

        assertEquals(testConstituency1.getConstituencyCandidates(), listConstituencyCandidates);

    }
}
