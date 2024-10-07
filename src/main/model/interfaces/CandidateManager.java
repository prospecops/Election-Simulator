package model.interfaces;

import java.util.List;

import model.Candidate;

public interface CandidateManager {

    /*
     * REQUIRES: Candidate is initialized 
     * MODIFIES: this
     * EFFECTS: adds candidate to list of candidates
     */
    void addCandidate(Candidate candidate);

    /*
     * REQUIRES: Candidate is initialized 
     * MODIFIES: this
     * EFFECTS: removes candidate from list of candidates
     */
    void removeCandidate(Candidate candidate);

    /*
     * EFFECTS: returns list of candidates
     */
    List<Candidate> getListCandidates();

}
