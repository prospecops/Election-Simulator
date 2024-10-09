package model;

import java.util.ArrayList;
import java.util.List;

// Represents a constituency having a constituency name, the Winning Candidate (if there's a clear winner) and listCandidates in the constituency.
public class Constituency {

    private String constituencyName;
    private Candidate constituencyWinner;
    private List<Candidate> listCandidates;

    /*
     * REQUIRES: constituencieName has non-zero length
     * EFFECTS: name of constituency is set to constituencyName, constituencywinner is null and listCandidates is empty
     */
     public Constituency(String constituencyName){
        this.constituencyName = constituencyName;
        this.constituencyWinner = null;
        this.listCandidates = new ArrayList<>();

     }

     //getters
     public String getConstituencieName(){
        return constituencyName;
     }

     public Candidate getConstituencyWinner(){
        return constituencyWinner;
     }

     //setters
     public void setConstituencyWinner(Candidate winningCandidate){
        this.constituencyWinner = winningCandidate;
     }

    public List<Candidate> getConstituencyCandidates(){
        return listCandidates;
    }

    /*
     * REQUIRES: candidate does not already exist in the election
     * MODIFIES: this
     * EFFECTS: adds the candidate to the constituency
     */
    public void addCandidateConstituency(Candidate candidate){
        listCandidates.add(candidate);
    }



}
