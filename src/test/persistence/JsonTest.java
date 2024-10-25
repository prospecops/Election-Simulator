package persistence;

import static org.junit.jupiter.api.Assertions.*;
import model.Candidate;
import model.Constituency;
import model.Election;
import model.ElectionSimulation;
import model.PoliticalParty;

import java.util.List;

public class JsonTest {

    protected void checkElectionSimulation(ElectionSimulation expected, ElectionSimulation actual) {
        assertEquals(expected.getListElections().size(), actual.getListElections().size());

        for (Election expectedElection: expected.getListElections()) {
            Election actualElection = findMatchingElection(expectedElection, actual.getListElections());
            checkElection(expectedElection, actualElection);
        }
    }

    private Election findMatchingElection(Election expected, List<Election> elections) {
        for (Election e : elections) {
            if (e.getElectionName().equals(expected.getElectionName())) {
                return e;
            }
        }
        return null;
    }

    protected void checkElection(Election expected, Election actual) {
        assertEquals(expected.getElectionName(), actual.getElectionName());
        assertEquals(expected.getElectionStatus(), actual.getElectionStatus());
        assertEquals(expected.getTotalElectionVR(), actual.getTotalElectionVR());

        if (expected.getWinningPoliticalParty() == null) {
            assertNull(actual.getWinningPoliticalParty());
        } else {
            assertEquals(expected.getWinningPoliticalParty().getPoliticalPartyName(), 
                         actual.getWinningPoliticalParty().getPoliticalPartyName());
        }

        checkPoliticalParties(expected.getListPoliticalParties(), actual.getListPoliticalParties());
        checkConstituencies(expected.getListConstituencies(), actual.getListConstituencies());
        checkCandidates(expected.getListCandidates(), actual.getListCandidates());
    }

    protected void checkPoliticalParties(List<PoliticalParty> expected, List<PoliticalParty> actual) {
        assertEquals(expected.size(), actual.size());

        for (PoliticalParty expectedParty : expected) {
            PoliticalParty actualParty = findMatchingPoliticalParty(expectedParty, actual);
            assertEquals(expectedParty.getListPartyCandidates().size(), actualParty.getListPartyCandidates().size());
            assertEquals(expectedParty.getNumWinningCandidates(), actualParty.getNumWinningCandidates());
            assertEquals(expectedParty.getTotalPartyVR(), actualParty.getTotalPartyVR());
            assertEquals(expectedParty.getListConstituencyWon().size(), actualParty.getListConstituencyWon().size());

        }
    }

    private PoliticalParty findMatchingPoliticalParty(PoliticalParty expected, List<PoliticalParty> parties) {
        for (PoliticalParty p : parties) {
            if (p.getPoliticalPartyName().equals(expected.getPoliticalPartyName())) {
                return p;
            }
        }
        return null;
    }

    protected void checkConstituencies(List<Constituency> expected, List<Constituency> actual) {
        assertEquals(expected.size(), actual.size());

        for (Constituency expectedConstituency : expected) {
            Constituency actualConstituency = findMatchingConstituency(expectedConstituency, actual);
            assertEquals(expectedConstituency.getConstituencyCandidates().size(), 
                    actualConstituency.getConstituencyCandidates().size());
            assertEquals(expectedConstituency.getConstituencyPoliticalPartys().size(), 
                    actualConstituency.getConstituencyPoliticalPartys().size());

            if (expectedConstituency.getConstituencyWinner() == null) {
                assertNull(actualConstituency.getConstituencyWinner());
            } else {
                assertEquals(expectedConstituency.getConstituencyWinner().getCandidateName(), 
                             actualConstituency.getConstituencyWinner().getCandidateName());
            }
        }
    }

    private Constituency findMatchingConstituency(Constituency expected, List<Constituency> constituencies) {
        for (Constituency c : constituencies) {
            if (c.getConstituencieName().equals(expected.getConstituencieName())) {
                return c;
            }
        }
        return null;
    }

    protected void checkCandidates(List<Candidate> expected, List<Candidate> actual) {
        assertEquals(expected.size(), actual.size());

        for (Candidate expectedCandidate : expected) {
            Candidate actualCandidate = findMatchingCandidate(expectedCandidate, actual);
            assertEquals(expectedCandidate.getTotalCandidateVR(), actualCandidate.getTotalCandidateVR());
            assertEquals(expectedCandidate.getCandidatePoliticalParty().getPoliticalPartyName(), 
                    actualCandidate.getCandidatePoliticalParty().getPoliticalPartyName());
            assertEquals(expectedCandidate.getTotalCandidateVR(), actualCandidate.getTotalCandidateVR());
            assertEquals(expectedCandidate.getCandidateWinningStatus(), actualCandidate.getCandidateWinningStatus());
            assertEquals(expectedCandidate.getCandidateConstituency().getConstituencieName(), 
                    actualCandidate.getCandidateConstituency().getConstituencieName());


        }
    }

    private Candidate findMatchingCandidate(Candidate expected, List<Candidate> candidates) {
        for (Candidate c : candidates) {
            if (c.getCandidateName().equals(expected.getCandidateName())) {
                return c;
            }
        }
        return null;
    }
}
