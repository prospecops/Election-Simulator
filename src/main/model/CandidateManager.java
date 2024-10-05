package model;

public interface CandidateManager {

    /*
     * REQUIRES: Candidate is initialized 
     * MODIFIES: this
     * EFFECTS: adds constituency to list of Constituencys
     */
    void addCandidate(Candidate candidate);

    /*
     * REQUIRES: Candidate is initialized 
     * MODIFIES: this
     * EFFECTS: removes constituency from list of Constituencys
     */
    void removeCandidate();

    /*
     * EFFECTS: returns list of candidates
     */
    void getCandidatelist();

}
