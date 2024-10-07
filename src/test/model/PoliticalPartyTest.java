package model;

import static org.junit.jupiter.api.Assertions.assertEquals;


import java.util.List;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PoliticalPartyTest {
    private PoliticalParty testPoliticalParty;
    private List<Candidate> testlistPartyCandidates;

    @BeforeEach
    void runBefore(){
        testPoliticalParty = new PoliticalParty("Conservative");
        testlistPartyCandidates = new ArrayList<>();
    }

    @Test
    void testConstructor(){
        assertEquals(testPoliticalParty.getPoliticalPartyName(), "Conservative");
        assertEquals(testPoliticalParty.getListPartyCandidates(), testlistPartyCandidates);
        assertEquals(testPoliticalParty.getNumWinningCandidates(), 0);
        assertEquals(testPoliticalParty.getTotalPartyVR(), 0);
        assertEquals(testPoliticalParty.getTotalPartyCV(), 0);
    }

}
