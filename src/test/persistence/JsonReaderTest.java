package persistence;

import model.Candidate;
import model.Constituency;
import model.Election;
import model.ElectionRunner;
import model.ElectionSimulation;
import model.PoliticalParty;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class JsonReaderTest extends JsonTest {

    @Test
    public void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/testReaderNoSuchFile.json");
        
        try {
            reader.read();
            fail("IOException expected");
            
        } catch (IOException e) {
            // Expected behavior
        }
    }

    @Test
    public void testReaderEmptySimulation() {
        try {
            JsonReader reader = new JsonReader("./data/testReaderEmptySimulation.json");
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025");
            ElectionSimulation.resetInstance();
            
            ElectionSimulation readSimulation = reader.read();
            
            checkElectionSimulation(es, readSimulation);
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    public void testReaderEmptyElection() {
        try {
            JsonReader reader = new JsonReader("./data/testReaderEmptyElection.json");
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025");
            ElectionSimulation.resetInstance();
            
            Election e = new Election("NDP Winning");
            es.addElection(e);
            
            ElectionSimulation readSimulation = reader.read();
            
            checkElectionSimulation(es, readSimulation);
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    public void testReaderOnlyConstituency() {
        try {
            JsonReader reader = new JsonReader("./data/testReaderOnlyConstituency.json");
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025");
            ElectionSimulation.resetInstance();
            
            Election e = new Election("NDP Winning");
            Constituency c1 = new Constituency("UBC");
            e.addConstituency(c1);
            es.addElection(e);
            
            ElectionSimulation readSimulation = reader.read();
            
            checkElectionSimulation(es, readSimulation);
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    public void testReaderOnlyPoliticalParty() {
        try {
            JsonReader reader = new JsonReader("./data/testReaderOnlyPoliticalParty.json");
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025");
            ElectionSimulation.resetInstance();
            
            Election e = new Election("NDP Winning");
            PoliticalParty p1 = new PoliticalParty("Liberal");
            e.addPoliticalParty(p1);
            es.addElection(e);
            
            ElectionSimulation readSimulation = reader.read();
            
            checkElectionSimulation(es, readSimulation);
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    public void testReaderSingleCandidateWithVotes() {
        try {
            JsonReader reader = new JsonReader("./data/testReaderSingleCandidateWithVotes.json");
            ElectionSimulation es = ElectionSimulation.getInstance("Canada 2025");
            ElectionSimulation.resetInstance();
            
            Election e = new Election("NDP Winning");
            PoliticalParty p1 = new PoliticalParty("Liberal");
            Constituency c1 = new Constituency("UBC");
            
            Candidate ca1 = new Candidate("Trudeau", p1, c1);
            ca1.setTotalCandidateVR(10);
            
            e.addPoliticalParty(p1);
            e.addConstituency(c1);
            e.addCandidate(ca1);
            es.addElection(e);
            
            ElectionSimulation readSimulation = reader.read();
            
            checkElectionSimulation(es, readSimulation);
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    public void testReaderMultipleCandidatesTie() {
        try {
            JsonReader reader = new JsonReader("./data/testReaderMultipleCandidatesTie.json");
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
            
            e.addPoliticalParty(p1);
            e.addPoliticalParty(p2);

            e.addConstituency(c1);

            e.addCandidate(ca1);
            e.addCandidate(ca2);
            es.addElection(e);

            ElectionRunner er = new ElectionRunner(e);
            er.runElection();
            
            ElectionSimulation readSimulation = reader.read();
            
            checkElectionSimulation(es, readSimulation);
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    public void testReaderMultipleCandidatesWinner() {
        try {
            JsonReader reader = new JsonReader("./data/testReaderMultipleCandidatesWinner.json");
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
            
            e.addPoliticalParty(p1);
            e.addPoliticalParty(p2);

            e.addConstituency(c1);
            
            e.addCandidate(ca1);
            e.addCandidate(ca2);
            
            e.setWinningParty(p1);
            es.addElection(e);
            
            ElectionRunner er = new ElectionRunner(e);
            er.runElection();

            ElectionSimulation readSimulation = reader.read();
            
            checkElectionSimulation(es, readSimulation);
            
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
    


}
