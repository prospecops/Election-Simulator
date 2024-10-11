package model;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ElectionTest {
    private Election testElection;
    private int testtotalElectionVR;
    private List<PoliticalParty> testListPoliticalParties;     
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
        
        testPoliticalParty1 = new PoliticalParty("NDP");
        testPoliticalParty2 = new PoliticalParty("Conservative");
        testPoliticalParty3 = new PoliticalParty("Liberal");
        
        testConstituency1 = new Constituency("Point Grey");
        testConstituency2 = new Constituency("Kistillano");
        testConstituency3 = new Constituency("UBC");

        testCandidate1 = new Candidate("Paul Ratchford", testPoliticalParty1, testConstituency1);
        testCandidate2 = new Candidate("Justin Trudeau", testPoliticalParty2, testConstituency2);
        testCandidate3 = new Candidate("Pierre poilievere", testPoliticalParty3, testConstituency3);
        
        testListCandidates = new ArrayList<>();
        testListPoliticalParties = new ArrayList<>();
        testListConstituencies = new ArrayList<>();
    }

    @Test
    void testConstructor(){
        assertEquals(testElection.getElectionName(), "Canada 2025");

        assertEquals(testElection.getTotalElectionVR(), 0);

        assertEquals(testElection.getListPoliticalParties(), testListPoliticalParties);
        assertEquals(testElection.getListCandidates(), testListCandidates);
        assertEquals(testElection.getListConstituencies(), testListConstituencies);

    }

    @Test
    void testAddCandidate() {
        assertEquals(testElection.getListCandidates(), testListCandidates);
    
        boolean added = testElection.addCandidate(testCandidate1);
        assertTrue(added);
        testListCandidates.add(testCandidate1);
        assertEquals(testElection.getListCandidates(), testListCandidates);
    
        added = testElection.addCandidate(testCandidate2);
        assertTrue(added);
        testListCandidates.add(testCandidate2);
        assertEquals(testElection.getListCandidates(), testListCandidates);
    
        added = testElection.addCandidate(testCandidate3);
        assertTrue(added);
        testListCandidates.add(testCandidate3);
        assertEquals(testElection.getListCandidates(), testListCandidates);
    
        added = testElection.addCandidate(testCandidate1); 
        assertFalse(added);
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
    void testAddPoliticalParty() {
        assertEquals(testElection.getListPoliticalParties(), testListPoliticalParties);
        
        boolean added = testElection.addPoliticalParty(testPoliticalParty1);
        assertTrue(added);
        testListPoliticalParties.add(testPoliticalParty1);
        assertEquals(testElection.getListPoliticalParties(), testListPoliticalParties);
        
        added = testElection.addPoliticalParty(testPoliticalParty2);
        assertTrue(added);
        testListPoliticalParties.add(testPoliticalParty2);
        assertEquals(testElection.getListPoliticalParties(), testListPoliticalParties);
        
        added = testElection.addPoliticalParty(testPoliticalParty3);
        assertTrue(added);
        testListPoliticalParties.add(testPoliticalParty3);
        assertEquals(testElection.getListPoliticalParties(), testListPoliticalParties);
        
        added = testElection.addPoliticalParty(testPoliticalParty1); 
        assertFalse(added);
        assertEquals(testElection.getListPoliticalParties(), testListPoliticalParties);
    }
    
    @Test
    void testGetCandidateByIndex() {
        assertNull(testElection.getCandidateByIndex("0"));
        assertNull(testElection.getCandidateByIndex("-1"));
        assertNull(testElection.getCandidateByIndex("abc"));
    
        testElection.addCandidate(testCandidate1);
    
        assertEquals(testElection.getCandidateByIndex("0"), testCandidate1);
        assertNull(testElection.getCandidateByIndex("1"));
        assertNull(testElection.getCandidateByIndex("-1"));
        assertNull(testElection.getCandidateByIndex("abc"));
    
        testElection.addCandidate(testCandidate2);
        testElection.addCandidate(testCandidate3);
    
        assertEquals(testElection.getCandidateByIndex("0"), testCandidate1);
        assertEquals(testElection.getCandidateByIndex("1"), testCandidate2);
        assertEquals(testElection.getCandidateByIndex("2"), testCandidate3);
        assertNull(testElection.getCandidateByIndex("3"));
        assertNull(testElection.getCandidateByIndex("-1"));
        assertNull(testElection.getCandidateByIndex("abc"));
    }
    
    @Test
    void testGetListCandidateNames() {
        List<String> expectedNames = new ArrayList<>();
        expectedNames.add("No candidate added to election");
        assertEquals(expectedNames, testElection.getListCandidateNames());

        expectedNames.remove(0);

        testElection.addCandidate(testCandidate1);
        expectedNames.add("0 - " + testCandidate1.getCandidateName());
        assertEquals(expectedNames, testElection.getListCandidateNames());
    
        testElection.addCandidate(testCandidate2);
        testElection.addCandidate(testCandidate3);
        expectedNames.add("1 - " + testCandidate2.getCandidateName());
        expectedNames.add("2 - " + testCandidate3.getCandidateName());
        assertEquals(expectedNames, testElection.getListCandidateNames());
    }
    
    @Test
    void testRemovePoliticalParty(){
        testElection.addPoliticalParty(testPoliticalPar