package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;


import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ElectionTest {
    private Election testElection;
    private int testTotalElectionRV;
    private int testtotalElectionVR;
    private List<PoliticalParty> testListPoliticalParties;     
    private PoliticalParty testPartyWithConfidence;            
    private List<Candidate> testListCandidates;
    private Candidate testCandidate1;
    private Candidate testCandidate2;
    private Candidate testCandidate3;



    @BeforeEach
    void setUp(){
        testElection = new Election("Canada 2025");
        testCandidate1 = new Candidate("Paul Ratchford");
        testCandidate2 = new Candidate("Justin Trudeau");
        testCandidate3 = new Candidate("Pierre poilievere");

        testListPoliticalParties = new ArrayList<>();
        testPartyWithConfidence = null;
        testListCandidates = new ArrayList<>();
    }

    @Test
    void testConstructor(){
        assertEquals(testElection.getElectionName(), "Canada 2025");
        assertEquals(testElection.getTotalElectionVotes(), 0);
        assertEquals(testElection.getTotalRegisteredVoters(), 0);
        assertEquals(testElection.getListPoliticalParties(), testListPoliticalParties);
        assertEquals(testElection.getPoliticalPartyWithConfidence(), null);
        assertEquals(testElection.getListCandidates(), testListCandidates);
    }

    @Test
    void testAddCandidate(){
        assertNull(testElection.getListCandidates());
        testElection.addCandidate(testCandidate1);
        testListCandidates.add(testCandidate1);
        assertEquals(testElection.getListCandidates(), testListCandidates);
        testElection.addCandidate(testCandidate2);
        testListCandidates.add(testCandidate2);
        testElection.addCandidate(testCandidate3);
        testListCandidates.add(testCandidate3);
        assertEquals(testElection.getListCandidates(), testListCandidates);
    }

    @Test
    void testRemoveCandidate(){
        testElection.addCandidate(testCandidate1);
        testElection.addCandidate(testCandidate2);
        testElection.addCandidate(testCandidate3);
        testListCandidates.add(testCandidate1);
        testListCandidates.add(testCandidate2);
        testListCandidates.add(testCandidate3);
        assertEquals(testElection.getListCandidates(), testListCandidates);

        testElection.removeCandidate(testCandidate1);
        testListCandidates.remove(testCandidate1);
        assertEquals(testElection.getListCandidates(), testListCandidates);

        testElection.removeCandidate(testCandidate3);
        testElection.removeCandidate(testCandidate2);
        
        testListCandidates.remove(testCandidate3);
        testListCandidates.remove(testCandidate2);

        assertEquals(testElection.getListCandidates(), testListCandidates);

    }


}
