package model;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// import org.junit.jupiter.api.BeforeEach;
// import org.junit.jupiter.api.Test;

public class ElectionRunnerTest {
    private ElectionRunner electionRunner;
    private Election testElection;
    
    private PoliticalParty testPoliticalParty1;
    private PoliticalParty testPoliticalParty2;
    private PoliticalParty testPoliticalParty3;

    private Candidate testCandidate1;
    private Candidate testCandidate2;
    private Candidate testCandidate3;
    private Candidate testCandidate4;
    private Candidate testCandidate5;



    private Constituency testConstituency1;
    private Constituency testConstituency2;
    private Constituency testConstituency3;

    @BeforeEach
    void setUp() {
        testElection = new Election("Canada 2025");

        testPoliticalParty1 = new PoliticalParty("Liberal");
        testPoliticalParty2 = new PoliticalParty("Conservative");
        testPoliticalParty3 = new PoliticalParty("NDP");

        testConstituency1 = new Constituency("Point Grey");
        testConstituency2 = new Constituency("Kitsilano");
        testConstituency3 = new Constituency("UBC");

        testCandidate1 = new Candidate("Justin Trudeau", testPoliticalParty1, testConstituency1);
        testCandidate2 = new Candidate("Pierre Poilievre", testPoliticalParty2, testConstituency2);
        testCandidate3 = new Candidate("Jagmeet Singh", testPoliticalParty3, testConstituency3);
        testCandidate4 = new Candidate("Extra lIberal", testPoliticalParty1, testConstituency2);
        testCandidate5 = new Candidate("Extra Conservative", testPoliticalParty2, testConstituency1);


        testElection.addPoliticalParty(testPoliticalParty1);
        testElection.addPoliticalParty(testPoliticalParty2);
        testElection.addPoliticalParty(testPoliticalParty3);

        testElection.addConstituency(testConstituency1);
        testElection.addConstituency(testConstituency2);
        testElection.addConstituency(testConstituency3);

        testElection.addCandidate(testCandidate1);
        testElection.addCandidate(testCandidate2);
        testElection.addCandidate(testCandidate3);
        testElection.addCandidate(testCandidate4);
        testElection.addCandidate(testCandidate5);



        electionRunner = new ElectionRunner(testElection);
    }

    @Test
    void testConstructor() {
        assertEquals(testElection, electionRunner.getElection());
    }

    @Test
    void testRunElection() {
        testCandidate1.setTotalCandidateVR(100);
        testCandidate2.setTotalCandidateVR(50);
        testCandidate3.setTotalCandidateVR(200);
    
        electionRunner.runElection();
    
        assertEquals(350, testElection.getTotalElectionVR()); 
        assertEquals(null, testElection.getWinningPoliticalParty()); 
        assertEquals("Tie", testElection.getElectionStatus()); 
    }
    

    @Test
    void testCalculateTotalVotesCast() {
        electionRunner.calculateTotalVotesCast();
        assertEquals(0, testElection.getTotalElectionVR());

        testCandidate1.setTotalCandidateVR(100);
        testCandidate2.setTotalCandidateVR(200);
        testCandidate3.setTotalCandidateVR(150);
        electionRunner.calculateTotalVotesCast();
        assertEquals(450, testElection.getTotalElectionVR());

        testCandidate1.setTotalCandidateVR(1000);
        testCandidate2.setTotalCandidateVR(5000);
        testCandidate3.setTotalCandidateVR(2500);
        electionRunner.calculateTotalVotesCast();
        assertEquals(8500, testElection.getTotalElectionVR());
    }

    @Test
    void testCalculateConstituencyWinningCandidate() {
        testCandidate1.setTotalCandidateVR(300);
        testCandidate2.setTotalCandidateVR(150);
        testCandidate3.setTotalCandidateVR(250);

        electionRunner.calculateConstituencyWinningCandidate();
        assertEquals(testCandidate1, testConstituency1.getConstituencyWinner());
        assertEquals(testCandidate2, testConstituency2.getConstituencyWinner());
        assertEquals(testCandidate3, testConstituency3.getConstituencyWinner());

        testCandidate1.setTotalCandidateVR(400);
        testCandidate2.setTotalCandidateVR(350);
        testCandidate3.setTotalCandidateVR(300);
        electionRunner.calculateConstituencyWinningCandidate();
        assertEquals(testCandidate1, testConstituency1.getConstituencyWinner());
        assertEquals(testCandidate2, testConstituency2.getConstituencyWinner());
        assertEquals(testCandidate3, testConstituency3.getConstituencyWinner());
    }

    @Test
    void testCalculatePoliticalPartyWinningCandidates() {
        testCandidate1.setTotalCandidateVR(100);
        testCandidate2.setTotalCandidateVR(150);
        testCandidate3.setTotalCandidateVR(200);
        electionRunner.calculateConstituencyWinningCandidate();

        electionRunner.calculatePoliticalPartyWinningCandidates();

        assertEquals(1, testPoliticalParty1.getNumWinningCandidates());
        assertEquals(1, testPoliticalParty2.getNumWinningCandidates());
        assertEquals(1, testPoliticalParty3.getNumWinningCandidates());
    }

    @Test
    void testCalculateElectionWinnerWithTie() {
        testCandidate1.setTotalCandidateVR(100);
        testCandidate2.setTotalCandidateVR(100);
        testCandidate3.setTotalCandidateVR(50);
        
        electionRunner.calculateConstituencyWinningCandidate();
        electionRunner.calculatePoliticalPartyWinningCandidates();
        electionRunner.calculateElectionWinner();

        assertEquals("Tie", testElection.getElectionStatus());
        assertNull(testElection.getWinningPoliticalParty());
    }

    @Test
    void testCalculateElectionWinnerWithNoVotes() {
        electionRunner.calculateConstituencyWinningCandidate();
        electionRunner.calculatePoliticalPartyWinningCandidates();
        electionRunner.calculateElectionWinner();

        assertEquals("Voter Boycott", testElection.getElectionStatus());
        assertNull(testElection.getWinningPoliticalParty());
    }

    @Test
    void testCalculateElectionWinnerWithMajority() {
        Candidate testCandidate4 = new Candidate("New Candidate", testPoliticalParty1, testConstituency2);
        
        testCandidate1.setTotalCandidateVR(200);
        testCandidate2.setTotalCandidateVR(100);
        testCandidate3.setTotalCandidateVR(50);
        testCandidate4.setTotalCandidateVR(150);
        
        testElection.addCandidate(testCandidate4);
        
        electionRunner.calculateConstituencyWinningCandidate();
        electionRunner.calculatePoliticalPartyWinningCandidates();
        electionRunner.calculateElectionWinner();
        
        assertEquals("Winner", testElection.getElectionStatus());
        assertEquals(testPoliticalParty1, testElection.getWinningPoliticalParty());
    }

    @Test
    void testCalculateElectionWinnerWithPartyBoycott() {
        testElection.getListPoliticalParties().clear();
        
        electionRunner.calculateConstituencyWinningCandidate();
        electionRunner.calculatePoliticalPartyWinningCandidates();
        electionRunner.calculateElectionWinner();

        assertEquals("Party Boycott", testElection.getElectionStatus());
        assertNull(testElection.getWinningPoliticalParty());
    }
    
    @Test
    void testCalculateElectionWinnerWithNoConstituencies() {
        testElection.getListConstituencies().clear();
        testElection.addCandidate(testCandidate1);

        electionRunner.calculateElectionWinner();

        assertEquals("No Constituency", testElection.getElectionStatus());
        assertNull(testElection.getWinningPoliticalParty());
    }

    @Test
    void testCalculateElectionWinnerWithNoCandidates() {
        testElection.getListCandidates().clear();
        testElection.addConstituency(testConstituency1);

        electionRunner.calculateElectionWinner();

        assertEquals("No Candidates", testElection.getElectionStatus());
        assertNull(testElection.getWinningPoliticalParty());
    }



    @Test
    void testPoliticalPartyWinnerCheckerWithMajority() {
        testCandidate1.setTotalCandidateVR(200);
        testCandidate2.setTotalCandidateVR(100);
        testCandidate3.setTotalCandidateVR(50);

        electionRunner.calculateConstituencyWinningCandidate();
        electionRunner.calculatePoliticalPartyWinningCandidates();

        assertEquals(testPoliticalParty1, electionRunner.politicalPartyWinnerChecker());
    }

    @Test
    void testPoliticalPartyWinnerCheckerWithTie() {
        testCandidate1.setTotalCandidateVR(200);
        testCandidate2.setTotalCandidateVR(200);
        testCandidate3.setTotalCandidateVR(50);

        electionRunner.calculateConstituencyWinningCandidate();
        electionRunner.calculatePoliticalPartyWinningCandidates();

        electionRunner.calculateElectionWinner();
        assertEquals(testPoliticalParty1, electionRunner.politicalPartyWinnerChecker()); 
        assertEquals("Tie", testElection.getElectionStatus());


    }


    @Test
    void  testPoliticalPartyWinnerCheckerWithNoVotes() {
        testCandidate1.setTotalCandidateVR(0);
        testCandidate2.setTotalCandidateVR(0);
        testCandidate3.setTotalCandidateVR(0);

        electionRunner.calculateConstituencyWinningCandidate();
        electionRunner.calculatePoliticalPartyWinningCandidates();
        electionRunner.calculateElectionWinner();

        assertEquals("Voter Boycott", testElection.getElectionStatus());
        assertNull(testElection.getWinningPoliticalParty());
    }

    @Test
    void testElectionTieCheckerNoTie() {
        Candidate testCandidate4 = new Candidate("Tom", testPoliticalParty1, testConstituency2);
        testElection.addCandidate(testCandidate4); 

        testCandidate1.setTotalCandidateVR(200);
        testCandidate2.setTotalCandidateVR(100); 
        testCandidate3.setTotalCandidateVR(50);
        testCandidate4.setTotalCandidateVR(500);
        electionRunner.runElection();


        PoliticalParty winningParty = electionRunner.politicalPartyWinnerChecker();
        assertFalse(electionRunner.electionTieChecker(winningParty));
    }

    @Test
    void testElectionTieCheckerWithTie() {
        testCandidate1.setTotalCandidateVR(200); 
        testCandidate2.setTotalCandidateVR(200); 
        testCandidate3.setTotalCandidateVR(50);  

        electionRunner.calculateConstituencyWinningCandidate();
        electionRunner.calculatePoliticalPartyWinningCandidates();

        PoliticalParty winningParty = electionRunner.politicalPartyWinnerChecker();
        assertTrue(electionRunner.electionTieChecker(winningParty));
    }
    
    @Test
    void testElectionTieCheckerWithTieMultipleConstituencies() {
        testCandidate1.setTotalCandidateVR(200); 
        testCandidate2.setTotalCandidateVR(200); 
        testCandidate4.setTotalCandidateVR(200);
        testCandidate5.setTotalCandidateVR(200);

        electionRunner.runElection();
        assertEquals ("All seat tied", electionRunner.getElection().getElectionStatus());
    }
}
