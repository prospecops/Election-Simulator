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
    private List<Constituency> testListConstituencies;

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
    void setUp(){
        testElection = new Election("Canada 2025");

        testCandidate1 = new Candidate("Paul Ratchford");
        testCandidate2 = new Candidate("Justin Trudeau");
        testCandidate3 = new Candidate("Pierre poilievere");
        
        testPoliticalParty1 = new PoliticalParty("NDP");
        testPoliticalParty2 = new PoliticalParty("Conservative");
        testPoliticalParty3 = new PoliticalParty("Liberal");

        testConstituency1 = new Constituency("Point Grey");
        testConstituency2 = new Constituency("Kistillano");
        testConstituency3 = new Constituency("UBC");
        
        testListCandidates = new ArrayList<>();
        testListPoliticalParties = new ArrayList<>();
        testListConstituencies = new ArrayList<>();

        testPartyWithConfidence = null;
    }

    @Test
    void testConstructor(){
        assertEquals(testElection.getElectionName(), "Canada 2025");

        assertEquals(testElection.getTotalElectionVotes(), 0);
        assertEquals(testElection.getTotalRegisteredVoters(), 0);

        assertEquals(testElection.getListPoliticalParties(), testListPoliticalParties);
        assertEquals(testElection.getListCandidates(), testListCandidates);
        assertEquals(testElection.getListConstituencies(), testListConstituencies);

        assertEquals(testElection.getPoliticalPartyWithConfidence(), null);
    }

    @Test
    void testAddCandidate(){
        assertEquals(testElection.getListCandidates(), testListCandidates);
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

    @Test
    void testAddPoliticalParty(){
        assertEquals(testElection.getListPoliticalParties(), testListPoliticalParties);
        testElection.addPoliticalParty(testPoliticalParty1);
        testListPoliticalParties.add(testPoliticalParty1);
        assertEquals(testElection.getListPoliticalParties(), testListPoliticalParties);
        testElection.addPoliticalParty(testPoliticalParty2);
        testListPoliticalParties.add(testPoliticalParty2);
        testElection.addPoliticalParty(testPoliticalParty3);
        testListPoliticalParties.add(testPoliticalParty3);
        assertEquals(testElection.getListPoliticalParties(), testListPoliticalParties);
    }

    @Test
    void testRemovePolitalParty(){
        testElection.addPoliticalParty(testPoliticalParty1);
        testElection.addPoliticalParty(testPoliticalParty2);
        testElection.addPoliticalParty(testPoliticalParty3);
        testListPoliticalParties.add(testPoliticalParty1);
        testListPoliticalParties.add(testPoliticalParty2);
        testListPoliticalParties.add(testPoliticalParty3);
        assertEquals(testElection.getListPoliticalParties(), testListPoliticalParties);

        testElection.removePoliticalParty(testPoliticalParty1);
        testListPoliticalParties.remove(testPoliticalParty1);
        assertEquals(testElection.getListPoliticalParties(), testListPoliticalParties);

        testElection.removePoliticalParty(testPoliticalParty3);
        testElection.removePoliticalParty(testPoliticalParty2);
        
        testListPoliticalParties.remove(testPoliticalParty3);
        testListPoliticalParties.remove(testPoliticalParty2);

        assertEquals(testElection.getListPoliticalParties(), testListPoliticalParties);
    }

    @Test
    void testAddConstituency(){
        assertEquals(testElection.getListConstituencies(), testListConstituencies);
        testElection.addConstituency(testConstituency1);
        testListConstituencies.add(testConstituency1);
        assertEquals(testElection.getListConstituencies(), testListConstituencies);
        testElection.addConstituency(testConstituency2);
        testListConstituencies.add(testConstituency2);
        testElection.addConstituency(testConstituency3);
        testListConstituencies.add(testConstituency3);
        assertEquals(testElection.getListConstituencies(), testListConstituencies);
    }

    @Test
    void testRemoveConstituency(){
        testElection.addConstituency(testConstituency1);
        testElection.addConstituency(testConstituency2);
        testElection.addConstituency(testConstituency3);
        testListConstituencies.add(testConstituency1);
        testListConstituencies.add(testConstituency2);
        testListConstituencies.add(testConstituency3);

        assertEquals(testElection.getListConstituencies(), testListConstituencies);

        testElection.removeConstituency(testConstituency1);
        testListConstituencies.remove(testConstituency1);
        assertEquals(testElection.getListConstituencies(), testListConstituencies);

        testElection.removeConstituency(testConstituency3);
        testElection.removeConstituency(testConstituency2);

        
        testListConstituencies.remove(testConstituency3);
        testListConstituencies.remove(testConstituency2);


        assertEquals(testElection.getListConstituencies(), testListConstituencies);
    }
}
