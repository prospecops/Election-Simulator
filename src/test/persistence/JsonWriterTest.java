package persistence;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

// import static org.junit.jupiter.api.Assertions.fail;

import java.io.IOException;

// import org.junit.Test;

import model.Candidate;
import model.Constituency;
import model.Election;
import model.ElectionRunner;
import model.ElectionSimulation;
import model.PoliticalParty;

// Source is the Json serialization example from Phase 2
public class JsonWriterTest extends JsonTest{
    // private ElectionSimulation es;


    @Test
    public void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            
        }
    }


    @Test
public void testWriterNullSimulation() {
    try {
        JsonWriter writer = new JsonWriter("./data/testWriterNullSimulation.json");
        writer.open();
        writer.write(null);
        fail("IllegalArgumentException was expected");
    } catch (IllegalArgumentException e) {
        assertEquals("ElectionSimulation instance is null.", e.getMessage());
    } catch (IOException e) {
        fail("IOException was unexpectedly thrown");
    }
}


    @Test
    public void testWriterEmptySimulation() {
        try {    
            // es.resetInstance();
            // es = ElectionSimulation.getInstance("Canada 2025");
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyES.json");
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025");
            ElectionSimulation.resetInstance();
            writer.open();
            writer.write(es); 
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterEmptyES.json");
            es = reader.read();
            assertEquals("Canada 2025", es.getSimulationName());
            assertTrue(es.getListElections().isEmpty());
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown");
        }
    }

    @Test
    public void testWriterEmptyElection() {
        try {    
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025"); 
            ElectionSimulation.resetInstance();
            Election e = new Election("NDP Winning");
            es.addElection(e);
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyElection.json");

            writer.open();
            writer.write(es); 
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterEmptyElection.json");
            ElectionSimulation readSimulation = reader.read();
            checkElectionSimulation(es, readSimulation);
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown");
        }
    }

    @Test
    public void testWriterEmptyElectionRunElection() {
        try {    
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025"); 
            ElectionSimulation.resetInstance();

            Election e = new Election("NDP Winning");
            es.addElection(e);
            ElectionRunner er = new ElectionRunner(e);
            er.runElection();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyElectionRunElection.json");

            writer.open();
            writer.write(es); 
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterEmptyElectionRunElection.json");
            ElectionSimulation readSimulation = reader.read();
            checkElectionSimulation(es, readSimulation);
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown");
        }
    }

    @Test
    public void testWriterOnlyConstituency() {
        try {   
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025"); 
            ElectionSimulation.resetInstance();

            Election e = new Election("NDP Winning");
            Constituency c1 = new Constituency("UBC");
            es.addElection(e);

            assertTrue(e.addConstituency(c1));
            assertFalse(e.addConstituency(c1));

            JsonWriter writer = new JsonWriter("./data/testWriterOnlyConstituency.json");

            writer.open();
            writer.write(es); 
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterOnlyConstituency.json");
            ElectionSimulation readSimulation = reader.read();
            checkElectionSimulation(es, readSimulation);
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown");
        }
    }

    @Test
    public void testWriterOnlyConstituencyRunElection() {
        try {   
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025"); 
            ElectionSimulation.resetInstance();

            Election e = new Election("NDP Winning");
            Constituency c1 = new Constituency("UBC");
            es.addElection(e);

            assertTrue(e.addConstituency(c1));
            assertFalse(e.addConstituency(c1));
            
            ElectionRunner er = new ElectionRunner(e);
            er.runElection();
            JsonWriter writer = new JsonWriter("./data/testWriterOnlyConstituencyRunElection.json");

            writer.open();
            writer.write(es); 
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterOnlyConstituencyRunElection.json");
            ElectionSimulation readSimulation = reader.read();
            checkElectionSimulation(es, readSimulation);
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown");
        }
    }

    @Test
    public void testWriterOnlyPoliticalParty() {
        try {   
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025"); 
            ElectionSimulation.resetInstance();

            Election e = new Election("NDP Winning");
            PoliticalParty p1 = new PoliticalParty("Liberal");
            es.addElection(e);

            assertTrue(e.addPoliticalParty(p1));
            assertFalse(e.addPoliticalParty(p1));
            
            JsonWriter writer = new JsonWriter("./data/testWriterOnlyPoliticalParty.json");

            writer.open();
            writer.write(es); 
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterOnlyPoliticalParty.json");
            ElectionSimulation readSimulation = reader.read();
            checkElectionSimulation(es, readSimulation);
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown");
        }
    }

    @Test
    public void testWriterOnlyPoliticalPartyRunElection() {
        try {   
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025"); 
            ElectionSimulation.resetInstance();

            Election e = new Election("NDP Winning");
            PoliticalParty p1 = new PoliticalParty("Liberal");
            es.addElection(e);

            assertTrue(e.addPoliticalParty(p1));
            assertFalse(e.addPoliticalParty(p1));
            
            ElectionRunner er = new ElectionRunner(e);
            er.runElection();
            JsonWriter writer = new JsonWriter("./data/testWriterOnlyPoliticalPartyRunElection.json");

            writer.open();
            writer.write(es); 
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterOnlyPoliticalPartyRunElection.json");
            ElectionSimulation readSimulation = reader.read();
            checkElectionSimulation(es, readSimulation);
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown");
        }
    }

    @Test
    public void testWriterNoCandidate() {
        try {   
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025"); 
            ElectionSimulation.resetInstance();

            Election e = new Election("NDP Winning");
            PoliticalParty p1 = new PoliticalParty("Liberal");
            Constituency c1 = new Constituency("UBC");

            es.addElection(e);

            assertTrue(e.addPoliticalParty(p1));
            assertTrue(e.addConstituency(c1));
            
            JsonWriter writer = new JsonWriter("./data/testWriterNoCandidate.json");

            writer.open();
            writer.write(es); 
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterNoCandidate.json");
            ElectionSimulation readSimulation = reader.read();
            checkElectionSimulation(es, readSimulation);
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown");
        }
    }

    @Test
    public void testWriterNoCandidateRunElection() {
        try {   
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025"); 
            ElectionSimulation.resetInstance();

            Election e = new Election("NDP Winning");
            PoliticalParty p1 = new PoliticalParty("Liberal");
            Constituency c1 = new Constituency("UBC");

            es.addElection(e);

            assertTrue(e.addPoliticalParty(p1));
            assertTrue(e.addConstituency(c1));
            
            ElectionRunner er = new ElectionRunner(e);
            er.runElection();
            JsonWriter writer = new JsonWriter("./data/testWriterNoCandidateRunElection.json");

            writer.open();
            writer.write(es); 
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterNoCandidateRunElection.json");
            ElectionSimulation readSimulation = reader.read();
            checkElectionSimulation(es, readSimulation);
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown");
        }
    }

    @Test
    public void testWriterSingleCandidateNoVotes() {
        try {
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025");
            ElectionSimulation.resetInstance();
    
            Election e = new Election("NDP Winning");
            
            PoliticalParty p1 = new PoliticalParty("Liberal");
            Constituency c1 = new Constituency("UBC");
            Candidate ca1 = new Candidate("Trudeau", p1, c1);
    
            es.addElection(e);
    
            assertTrue(e.addPoliticalParty(p1));
    
            assertTrue(e.addConstituency(c1));
    
            assertTrue(e.addCandidate(ca1));
            assertFalse(e.addCandidate(ca1)); 
    
            JsonWriter writer = new JsonWriter("./data/testWriterSingleCandidateNoVotes.json");
            writer.open();
            writer.write(es);
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterSingleCandidateNoVotes.json");
            ElectionSimulation readSimulation = reader.read();
    
            assertEquals(es.getSimulationName(), readSimulation.getSimulationName());
            assertEquals(es.getListElections().size(), readSimulation.getListElections().size());

            checkElectionSimulation(es, readSimulation);
    
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown: " + e.getMessage());
        }
    }

    @Test
    public void testWriterSingleCandidateNoVotesRunElection() {
        try {
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025");
            ElectionSimulation.resetInstance();
    
            Election e = new Election("NDP Winning");
            
            PoliticalParty p1 = new PoliticalParty("Liberal");
            Constituency c1 = new Constituency("UBC");
            Candidate ca1 = new Candidate("Trudeau", p1, c1);
    
            es.addElection(e);
    
            assertTrue(e.addPoliticalParty(p1));
    
            assertTrue(e.addConstituency(c1));
    
            assertTrue(e.addCandidate(ca1));
            assertFalse(e.addCandidate(ca1)); 
    
            ElectionRunner er = new ElectionRunner(e);
            er.runElection();

            JsonWriter writer = new JsonWriter("./data/testWriterSingleCandidateNoVotesRunElection.json");
            writer.open();
            writer.write(es);
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterSingleCandidateNoVotesRunElection.json");
            ElectionSimulation readSimulation = reader.read();
    
            assertEquals(es.getSimulationName(), readSimulation.getSimulationName());
            assertEquals(es.getListElections().size(), readSimulation.getListElections().size());

            checkElectionSimulation(es, readSimulation);
    
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown: " + e.getMessage());
        }
    }

    @Test
    public void testWriterSingleCandidateWithVotes() {
        try {
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025");
            ElectionSimulation.resetInstance();
    
            Election e = new Election("NDP Winning");
            
            PoliticalParty p1 = new PoliticalParty("Liberal");
            Constituency c1 = new Constituency("UBC");
            Candidate ca1 = new Candidate("Trudeau", p1, c1);
    
            es.addElection(e);
    
            assertTrue(e.addPoliticalParty(p1));
    
            assertTrue(e.addConstituency(c1));
    
            assertTrue(e.addCandidate(ca1));
            assertFalse(e.addCandidate(ca1)); 
        
            ca1.setTotalCandidateVR(10);
    
            JsonWriter writer = new JsonWriter("./data/testWriterSingleCandidateWithVotes.json");
            writer.open();
            writer.write(es);
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterSingleCandidateWithVotes.json");
            ElectionSimulation readSimulation = reader.read();
    
            assertEquals(es.getSimulationName(), readSimulation.getSimulationName());
            assertEquals(es.getListElections().size(), readSimulation.getListElections().size());

            checkElectionSimulation(es, readSimulation);
    
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown: " + e.getMessage());
        }
    }

    @Test
    public void testWriterSingleCandidateWithVotesRunElection() {
        try {
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025");
            ElectionSimulation.resetInstance();
    
            Election e = new Election("NDP Winning");
            
            PoliticalParty p1 = new PoliticalParty("Liberal");
            Constituency c1 = new Constituency("UBC");
            Candidate ca1 = new Candidate("Trudeau", p1, c1);
    
            es.addElection(e);
    
            assertTrue(e.addPoliticalParty(p1));
    
            assertTrue(e.addConstituency(c1));
    
            assertTrue(e.addCandidate(ca1));
            assertFalse(e.addCandidate(ca1)); 
        
            ca1.setTotalCandidateVR(10);
    
            ElectionRunner er = new ElectionRunner(e);
            er.runElection();
    
            JsonWriter writer = new JsonWriter("./data/testWriterSingleCandidateWithVotesRunElection.json");
            writer.open();
            writer.write(es);
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterSingleCandidateWithVotesRunElection.json");
            ElectionSimulation readSimulation = reader.read();
    
            assertEquals(es.getSimulationName(), readSimulation.getSimulationName());
            assertEquals(es.getListElections().size(), readSimulation.getListElections().size());

            checkElectionSimulation(es, readSimulation);
    
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown: " + e.getMessage());
        }
    }

    @Test
    public void testWriterMultipleCandidatesNoVotes() {
        try {
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025");
            ElectionSimulation.resetInstance();
    
            Election e = new Election("NDP Winning");
            
            PoliticalParty p1 = new PoliticalParty("Liberal");
            PoliticalParty p2 = new PoliticalParty("Conservative");

            Constituency c1 = new Constituency("UBC");
            Candidate ca1 = new Candidate("Trudeau", p1, c1);
            Candidate ca2 = new Candidate("Poliviere", p2, c1);

    
            es.addElection(e);
    
            assertTrue(e.addPoliticalParty(p1));
            assertTrue(e.addPoliticalParty(p2));

            assertTrue(e.addConstituency(c1));
    
            assertTrue(e.addCandidate(ca1));
            assertTrue(e.addCandidate(ca2));
            
            JsonWriter writer = new JsonWriter("./data/testWriterMultipleCandidatesNoVotes.json");
            writer.open();
            writer.write(es);
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterMultipleCandidatesNoVotes.json");
            ElectionSimulation readSimulation = reader.read();
    
            assertEquals(es.getSimulationName(), readSimulation.getSimulationName());
            assertEquals(es.getListElections().size(), readSimulation.getListElections().size());

            checkElectionSimulation(es, readSimulation);
    
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown: " + e.getMessage());
        }
    }

    @Test
    public void testWriterMultipleCandidatesNoVotesRunElection() {
        try {
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025");
            ElectionSimulation.resetInstance();
    
            Election e = new Election("NDP Winning");
            
            PoliticalParty p1 = new PoliticalParty("Liberal");
            PoliticalParty p2 = new PoliticalParty("Conservative");

            Constituency c1 = new Constituency("UBC");
            Candidate ca1 = new Candidate("Trudeau", p1, c1);
            Candidate ca2 = new Candidate("Poliviere", p2, c1);

    
            es.addElection(e);
    
            assertTrue(e.addPoliticalParty(p1));
            assertTrue(e.addPoliticalParty(p2));
    
            assertTrue(e.addConstituency(c1));
    
            assertTrue(e.addCandidate(ca1));
            assertTrue(e.addCandidate(ca2));
            
            ElectionRunner er = new ElectionRunner(e);
            er.runElection();
    
            JsonWriter writer = new JsonWriter("./data/testWriterMultipleCandidatesNoVotes.json");
            writer.open();
            writer.write(es);
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterMultipleCandidatesNoVotes.json");
            ElectionSimulation readSimulation = reader.read();
    
            assertEquals(es.getSimulationName(), readSimulation.getSimulationName());
            assertEquals(es.getListElections().size(), readSimulation.getListElections().size());

            checkElectionSimulation(es, readSimulation);
    
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown: " + e.getMessage());
        }
    }
    

    @Test
    public void testWriterMultipleCandidatesTie() {
        try {
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025");
            ElectionSimulation.resetInstance();
    
            Election e = new Election("NDP Winning");
            
            PoliticalParty p1 = new PoliticalParty("Liberal");
            PoliticalParty p2 = new PoliticalParty("Conservative");

            Constituency c1 = new Constituency("UBC");
            Candidate ca1 = new Candidate("Trudeau", p1, c1);
            Candidate ca2 = new Candidate("Poliviere", p2, c1);

            ca1.setTotalCandidateVR(5);
            ca2.setTotalCandidateVR(5);
    
            es.addElection(e);
    
            assertTrue(e.addPoliticalParty(p1));
            assertTrue(e.addPoliticalParty(p2));

    
            assertTrue(e.addConstituency(c1));
    
            assertTrue(e.addCandidate(ca1));
            assertTrue(e.addCandidate(ca2));
            
            ElectionRunner er = new ElectionRunner(e);
            er.runElection();
    
            JsonWriter writer = new JsonWriter("./data/testWriterMultipleCandidatesTie.json");
            writer.open();
            writer.write(es);
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterMultipleCandidatesTie.json");
            ElectionSimulation readSimulation = reader.read();
    
            assertEquals(es.getSimulationName(), readSimulation.getSimulationName());
            assertEquals(es.getListElections().size(), readSimulation.getListElections().size());

            checkElectionSimulation(es, readSimulation);
    
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown: " + e.getMessage());
        }
    }

    @Test
    public void testWriterMultipleCandidatesWinner() {
        try {
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025");
            ElectionSimulation.resetInstance();
    
            Election e = new Election("NDP Winning");
            
            PoliticalParty p1 = new PoliticalParty("Liberal");
            PoliticalParty p2 = new PoliticalParty("Conservative");

            Constituency c1 = new Constituency("UBC");
            Candidate ca1 = new Candidate("Trudeau", p1, c1);
            Candidate ca2 = new Candidate("Poliviere", p2, c1);

            ca1.setTotalCandidateVR(6);
            ca2.setTotalCandidateVR(5);
    
            es.addElection(e);
    
            assertTrue(e.addPoliticalParty(p1));
            assertTrue(e.addPoliticalParty(p2));
    
            assertTrue(e.addConstituency(c1));
    
            assertTrue(e.addCandidate(ca1));
            assertTrue(e.addCandidate(ca2));
            
            ElectionRunner er = new ElectionRunner(e);
            er.runElection();
    
            JsonWriter writer = new JsonWriter("./data/testWriterMultipleCandidatesWinner.json");
            writer.open();
            writer.write(es);
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterMultipleCandidatesWinner.json");
            ElectionSimulation readSimulation = reader.read();
    
            assertEquals(es.getSimulationName(), readSimulation.getSimulationName());
            assertEquals(es.getListElections().size(), readSimulation.getListElections().size());

            checkElectionSimulation(es, readSimulation);
    
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown: " + e.getMessage());
        }
    }

    @Test
    public void testWriterMultipleConstituenciesTie() {
        try {
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025");
            ElectionSimulation.resetInstance();
    
            Election e = new Election("NDP Winning");
            
            PoliticalParty p1 = new PoliticalParty("Liberal");
            PoliticalParty p2 = new PoliticalParty("Conservative");

            Constituency c1 = new Constituency("UBC");
            Constituency c2 = new Constituency("KITS");

            Candidate ca1 = new Candidate("Trudeau", p1, c1);
            Candidate ca2 = new Candidate("Poliviere", p2, c1);
            Candidate ca3 = new Candidate("Liberal Second Candidate", p1, c2);
            Candidate ca4 = new Candidate("Conservative Second Candidate", p2, c2);

            ca1.setTotalCandidateVR(6);
            ca2.setTotalCandidateVR(5);
    

            ca3.setTotalCandidateVR(7);
            ca4.setTotalCandidateVR(8);

            es.addElection(e);
    
            assertTrue(e.addPoliticalParty(p1));
            assertTrue(e.addPoliticalParty(p2));

    
            assertTrue(e.addConstituency(c1));
            assertTrue(e.addConstituency(c2));

    
            assertTrue(e.addCandidate(ca1));
            assertTrue(e.addCandidate(ca2));
            assertTrue(e.addCandidate(ca3));
            assertTrue(e.addCandidate(ca4));

            
            ElectionRunner er = new ElectionRunner(e);
            er.runElection();
    
            JsonWriter writer = new JsonWriter("./data/testWriterMultipleConstituenciesTie.json");
            writer.open();
            writer.write(es);
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterMultipleConstituenciesTie.json");
            ElectionSimulation readSimulation = reader.read();
    
            assertEquals(es.getSimulationName(), readSimulation.getSimulationName());
            assertEquals(es.getListElections().size(), readSimulation.getListElections().size());

            checkElectionSimulation(es, readSimulation);
    
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown: " + e.getMessage());
        }
    }

    @Test
    public void testWriterMultipleConstituenciesWinner() {
        try {
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025");
            ElectionSimulation.resetInstance();
    
            Election e = new Election("NDP Winning");
            
            PoliticalParty p1 = new PoliticalParty("Liberal");
            PoliticalParty p2 = new PoliticalParty("Conservative");

            Constituency c1 = new Constituency("UBC");
            Constituency c2 = new Constituency("KITS");

            Candidate ca1 = new Candidate("Trudeau", p1, c1);
            Candidate ca2 = new Candidate("Poliviere", p2, c1);
            Candidate ca3 = new Candidate("Liberal Second Candidate", p1, c2);
            Candidate ca4 = new Candidate("Conservative Second Candidate", p2, c2);

            ca1.setTotalCandidateVR(5);
            ca2.setTotalCandidateVR(6);
    

            ca3.setTotalCandidateVR(7);
            ca4.setTotalCandidateVR(8);
    
            es.addElection(e);
    
            assertTrue(e.addPoliticalParty(p1));
            assertTrue(e.addPoliticalParty(p2));

    
            assertTrue(e.addConstituency(c1));
            assertTrue(e.addConstituency(c2));

    
            assertTrue(e.addCandidate(ca1));
            assertTrue(e.addCandidate(ca2));
            assertTrue(e.addCandidate(ca3));
            assertTrue(e.addCandidate(ca4));

            
            ElectionRunner er = new ElectionRunner(e);
            er.runElection();
    
            JsonWriter writer = new JsonWriter("./data/testWriterMultipleConstituenciesWinner.json");
            writer.open();
            writer.write(es);
            writer.close();
    
            JsonReader reader = new JsonReader("./data/testWriterMultipleConstituenciesWinner.json");
            ElectionSimulation readSimulation = reader.read();
    
            assertEquals(es.getSimulationName(), readSimulation.getSimulationName());
            assertEquals(es.getListElections().size(), readSimulation.getListElections().size());

            checkElectionSimulation(es, readSimulation);
    
        } catch (IOException e) {
            fail("Exception was unexpectedly thrown: " + e.getMessage());
        }
    }
    
}
