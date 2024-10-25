package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;


public class ElectionTest {
    private Election testElection;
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
    void setUp() {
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
    void testConstructor() {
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
    void testRemoveCandidate() {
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
    void testRemovePoliticalParty() {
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
    void testGetPoliticalPartyByIndex() {
        assertNull(testElection.getPoliticalPartyByIndex("0"));
        assertNull(testElection.getPoliticalPartyByIndex("-1"));
        assertNull(testElection.getPoliticalPartyByIndex("abc"));
    
        testElection.addPoliticalParty(testPoliticalParty1);
        assertEquals(testElection.getPoliticalPartyByIndex("0"), testPoliticalParty1);
        assertNull(testElection.getPoliticalPartyByIndex("1"));
        assertNull(testElection.getPoliticalPartyByIndex("-1"));
        assertNull(testElection.getPoliticalPartyByIndex("abc"));
    
        testElection.addPoliticalParty(testPoliticalParty2);
        testElection.addPoliticalParty(testPoliticalParty3);
        assertEquals(testElection.getPoliticalPartyByIndex("0"), testPoliticalParty1);
        assertEquals(testElection.getPoliticalPartyByIndex("1"), testPoliticalParty2);
        assertEquals(testElection.getPoliticalPartyByIndex("2"), testPoliticalParty3);
        assertNull(testElection.getPoliticalPartyByIndex("-1"));
        assertNull(testElection.getPoliticalPartyByIndex("abc"));
    }
    
    @Test
    void testGetListPoliticalPartyNames() {
        List<String> expectedNames = new ArrayList<>();
        expectedNames.add("No political party added to election");
        assertEquals(expectedNames, testElection.getListPoliticalPartyNames());
        expectedNames.remove(0);

        testElection.addPoliticalParty(testPoliticalParty1);
        expectedNames.add("0 - " + testPoliticalParty1.getPoliticalPartyName());
        assertEquals(expectedNames, testElection.getListPoliticalPartyNames());
    
        testElection.addPoliticalParty(testPoliticalParty2);
        testElection.addPoliticalParty(testPoliticalParty3);
        expectedNames.add("1 - " + testPoliticalParty2.getPoliticalPartyName());
        expectedNames.add("2 - " + testPoliticalParty3.getPoliticalPartyName());
        assertEquals(expectedNames, testElection.getListPoliticalPartyNames());
    }
    
    

    @Test
    void testAddConstituency() {
        assertEquals(testElection.getListConstituencies(), testListConstituencies);

        boolean added = testElection.addConstituency(testConstituency1);
        assertTrue(added);
        testListConstituencies.add(testConstituency1);
        assertEquals(testElection.getListConstituencies(), testListConstituencies);

        added = testElection.addConstituency(testConstituency2);
        assertTrue(added);
        testListConstituencies.add(testConstituency2);
        assertEquals(testElection.getListConstituencies(), testListConstituencies);

        added = testElection.addConstituency(testConstituency3);
        assertTrue(added);
        testListConstituencies.add(testConstituency3);
        assertEquals(testElection.getListConstituencies(), testListConstituencies);

        added = testElection.addConstituency(testConstituency1);
        assertFalse(added);
        assertEquals(testElection.getListConstituencies(), testListConstituencies);
    }



    @Test
    void testRemoveConstituency() {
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

    @Test
    void testGetConstituencyByIndex() {
        assertNull(testElection.getConstituencyByIndex("0"));
        assertNull(testElection.getConstituencyByIndex("-1"));
        assertNull(testElection.getConstituencyByIndex("abc"));
    
        testElection.addConstituency(testConstituency1);
    
        assertEquals(testElection.getConstituencyByIndex("0"), testConstituency1);
        assertNull(testElection.getConstituencyByIndex("1"));
        assertNull(testElection.getConstituencyByIndex("-1"));
        assertNull(testElection.getConstituencyByIndex("abc"));
    
        testElection.addConstituency(testConstituency2);
        testElection.addConstituency(testConstituency3);
    
        assertEquals(testElection.getConstituencyByIndex("0"), testConstituency1);
        assertEquals(testElection.getConstituencyByIndex("1"), testConstituency2);
        assertEquals(testElection.getConstituencyByIndex("2"), testConstituency3);
        assertNull(testElection.getConstituencyByIndex("3"));
        assertNull(testElection.getConstituencyByIndex("-1"));
        assertNull(testElection.getConstituencyByIndex("abc"));
    }
     
    @Test
    void testGetListConstituenciesNames() {
        List<String> expectedNames = new ArrayList<>();
        expectedNames.add("No constituency added to election");
        assertEquals(expectedNames, testElection.getListConstituenciesNames());
        expectedNames.remove(0);

        testElection.addConstituency(testConstituency1);
        expectedNames.add("0 - " + testConstituency1.getConstituencieName());
        assertEquals(expectedNames, testElection.getListConstituenciesNames());
    
        testElection.addConstituency(testConstituency2);
        testElection.addConstituency(testConstituency3);
        expectedNames.add("1 - " + testConstituency2.getConstituencieName());
        expectedNames.add("2 - " + testConstituency3.getConstituencieName());
        assertEquals(expectedNames, testElection.getListConstituenciesNames());
    }

    @Test
    void testCheckTotalCandidateVR() {
        assertEquals(Integer.valueOf(0), testElection.checkValidVotesReceivedQuantity("0"));
        assertEquals(Integer.valueOf(100), testElection.checkValidVotesReceivedQuantity("100"));
        assertEquals(Integer.valueOf(500), testElection.checkValidVotesReceivedQuantity("500"));
    
        assertNull(testElection.checkValidVotesReceivedQuantity("-1"));
        assertNull(testElection.checkValidVotesReceivedQuantity("abc")); 
        assertNull(testElection.checkValidVotesReceivedQuantity("12ab"));
        assertNull(testElection.checkValidVotesReceivedQuantity("1.5")); 
    
        assertNull(testElection.checkValidVotesReceivedQuantity(""));
    
        // Set the total votes and verify
        testElection.setTotalElectionVR(600);
        assertEquals(600, testElection.getTotalElectionVR());
    }

    @Test
    void testGetUnIndexedListConstituenciesNames() {
        List<String> expectedNames = new ArrayList<>();
        expectedNames.add("No constituency added to election");
        assertEquals(expectedNames, testElection.getUnIndexedListConstituenciesNames());
        expectedNames.remove(0);
        
        testElection.addConstituency(testConstituency1);
        expectedNames.add(testConstituency1.getConstituencieName());
        assertEquals(expectedNames, testElection.getUnIndexedListConstituenciesNames());

        testElection.addConstituency(testConstituency2);
        testElection.addConstituency(testConstituency3);
        expectedNames.add(testConstituency2.getConstituencieName());
        expectedNames.add(testConstituency3.getConstituencieName());
        assertEquals(expectedNames, testElection.getUnIndexedListConstituenciesNames());
    }

    @Test
    void testGetUnIndexedListCandidateNames() {
        List<String> expectedNames = new ArrayList<>();
        expectedNames.add("No candidate added to election");

        assertEquals(expectedNames, testElection.getUnIndexedListCandidateNames());
        expectedNames.remove(0);

        testElection.addCandidate(testCandidate1);
        expectedNames.add(testCandidate1.getCandidateName());
        assertEquals(expectedNames, testElection.getUnIndexedListCandidateNames());

        testElection.addCandidate(testCandidate2);
        testElection.addCandidate(testCandidate3);
        expectedNames.add(testCandidate2.getCandidateName());
        expectedNames.add(testCandidate3.getCandidateName());
        assertEquals(expectedNames, testElection.getUnIndexedListCandidateNames());
    }

    @Test
    void testGetUnIndexedListPoliticalPartyNames() {
        List<String> expectedNames = new ArrayList<>();
        expectedNames.add("No political party added to election");
        assertEquals(expectedNames, testElection.getUnIndexedListPoliticalPartyNames());
        
        expectedNames.remove(0);

        testElection.addPoliticalParty(testPoliticalParty1);
        expectedNames.add(testPoliticalParty1.getPoliticalPartyName());
        assertEquals(expectedNames, testElection.getUnIndexedListPoliticalPartyNames());

        testElection.addPoliticalParty(testPoliticalParty2);
        testElection.addPoliticalParty(testPoliticalParty3);
        expectedNames.add(testPoliticalParty2.getPoliticalPartyName());
        expectedNames.add(testPoliticalParty3.getPoliticalPartyName());
        assertEquals(expectedNames, testElection.getUnIndexedListPoliticalPartyNames());
    }

    @Test
    void testWinningPartyGetterTieAndBoycottCases() {
        testElection.setElectionStatus("Tie");
        assertEquals("There was a tie in the election, no winner", testElection.winningPartyGetter());
    
        testElection.setElectionStatus("Party Boycott");
        assertEquals(
                "The election was boycott by Political partys (no political partys in election)",
                testElection.winningPartyGetter()
        );
    
        testElection.setElectionStatus("Voter Boycott");
        assertEquals("The election was boycott by Voters (no votes were cast)", testElection.winningPartyGetter());
    
        testElection.setElectionStatus("No Candidates");
        assertEquals("There were no candidates in the election, winner undetermined",
                testElection.winningPartyGetter());
    
        testElection.setElectionStatus("No Constituency");
        assertEquals("There were no constituencys in the election, winner undetermined",
                testElection.winningPartyGetter());
    }

        @Test
    void testConstituencyTieScenario() {
        testElection.addPoliticalParty(testPoliticalParty1);
        testElection.addPoliticalParty(testPoliticalParty2);

        testElection.addConstituency(testConstituency1);
        testElection.addConstituency(testConstituency2);

        Candidate testCandidate4 = new Candidate("Second NDP Candidate", testPoliticalParty1, testConstituency2);

        testElection.addCandidate(testCandidate1);
        testElection.addCandidate(testCandidate2);
        testElection.addCandidate(testCandidate3);
        testElection.addCandidate(testCandidate4);

        testCandidate1.setTotalCandidateVR(15);
        testCandidate2.setTotalCandidateVR(20);
        testCandidate4.setTotalCandidateVR(8);

        testPoliticalParty1.addWinningConstituency(testConstituency1);
        testPoliticalParty2.addWinningConstituency(testConstituency2);

        testElection.setElectionStatus("All seat tied");

        assertEquals("All constituencys were tied", testElection.winningPartyGetter());
    }

    
    @Test
    void testWinningPartyGetterWinnerAndErrorCases() {
        testElection.addPoliticalParty(testPoliticalParty1);
        testElection.addPoliticalParty(testPoliticalParty2);
    
        testElection.addConstituency(testConstituency1);
        testElection.addConstituency(testConstituency2);
    
        testElection.setElectionStatus("Winner");
        testElection.setWinningParty(testPoliticalParty1);
    
        testPoliticalParty1.addWinningConstituency(testConstituency1);
        testPoliticalParty1.addWinningConstituency(testConstituency2);
    
        testPoliticalParty1.setNumWinningCandidates();
        testPoliticalParty2.setNumWinningCandidates();
        testPoliticalParty3.setNumWinningCandidates();
    
        assertEquals("NDP won the most constituencys 2 out of 2",testElection.winningPartyGetter());
    
        testElection.setElectionStatus("Unknown Status");
        assertEquals("there was a critical error if you see this message", testElection.winningPartyGetter());
    }                
    
    @Test
    void testGetElectionResults() {
        String expectedResults = "Election info:\n"
                + "Election name: Canada 2025\n"
                + "Winning Party:There was a tie in the election, no winner\n"
                + "Political Partys []\n"
                + "Constituencys: []\n"
                + "Candidates: []\n"
                + "Total votes Cast: 0\n";
    
        testElection.addPoliticalParty(testPoliticalParty1);
        testElection.addConstituency(testConstituency1);
        testElection.addCandidate(testCandidate1);
        testElection.setElectionStatus("Winner");
        testElection.setWinningParty(testPoliticalParty1);
        testElection.setTotalElectionVR(500);
    
        expectedResults = "Election info:\n"
                + "Election name: Canada 2025\n"
                + "Winning Party: NDP won the most constituencys 0 out of 1\n"
                + "Political Partys: [NDP]\n"
                + "Constituencys: [Point Grey]\n"
                + "Candidates: [Paul Ratchford]\n"
                + "Total votes Cast: 500\n";
    
        assertEquals(expectedResults, testElection.getElectionResults());
    
        assertEquals(testPoliticalParty1, testElection.getWinningPoliticalParty());
        assertEquals("Winner", testElection.getElectionStatus());
    }
            
}
