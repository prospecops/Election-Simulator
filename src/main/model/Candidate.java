package model;

// Represents a candidate having a candidateName, political party affiliation,
// total votes recevied by the candidate and their winning status and constituency.
public class Candidate {
    private String candidateName;
    private PoliticalParty candidatePoliticalParty;
    private int totalCandidateVR;
    private String winningStatus;
    private Constituency candidateConstituency;

    /*
     * REQUIRES: candidateName has non-Zero length
     * EFFECTS: name of the candidate is set to candidateName, candidate's political party is
     * not affiliated with any party, total votes received by candidate is 0, winnning status
     * is not set and constituency is not set.
     */
    public Candidate(String candidateName){
        this.candidateName = candidateName;
        candidatePoliticalParty = null;
        totalCandidateVR = 0;
        winningStatus = null;
        candidateConstituency = null;
    }

    // getters
    public String getCandidateName(){
        return candidateName;
    }

    public PoliticalParty getCandidatePoliticalParty(){
        return candidatePoliticalParty;
    }

    public int getTotalCandidateVR(){
        return totalCandidateVR;
    }

    public String getCandidateWinningStatus(){
        return winningStatus;
    }

    public Constituency getCandidateConstituency(){
        return candidateConstituency;
    }

}
