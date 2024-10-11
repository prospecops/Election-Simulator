package model;

// Represents a candidate having a candidateName, political party affiliation,
// total votes recevied by the candidate and their winning status and constituency.
public class Candidate {
    private String candidateName;                                       //add comments
    private PoliticalParty candidatePoliticalParty;
    private int totalCandidateVR;
    private String winningStatus;
    private Constituency candidateConstituency;
    private static final String ELECTION_WINNER = "Winner";
    private static final String ELECTION_NOT_WINNER = "Not Winner";

    /*
     * REQUIRES: candidateName has non-Zero length
     * EFFECTS: name of the candidate is set to candidateName, candidate's political party is
     * not affiliated with any party, total votes received by candidate is 0, winnning status
     * is not set and constituency is not set.
     */
    public Candidate(String candidateName, PoliticalParty candidatePoliticalParty, Constituency candidateConstituency) {
        this.candidateName = candidateName;
        this.candidatePoliticalParty = candidatePoliticalParty;
        this.candidateConstituency = candidateConstituency;
        candidatePoliticalParty = null;
        totalCandidateVR = 0;
        winningStatus = ELECTION_NOT_WINNER;
    }

    // getters
    public String getCandidateName() {
        return candidateName;
    }

    public PoliticalParty getCandidatePoliticalParty() {
        return candidatePoliticalParty;
    }

    public int getTotalCandidateVR() {
        return totalCandidateVR;
    }

    public String getCandidateWinningStatus() {
        return winningStatus;
    }

    public Constituency getCandidateConstituency() {
        return candidateConstituency;
    }

    public void setElectionWinner() {
        this.winningStatus = ELECTION_WINNER;
    }

    
    public boolean checkPartyPresenseInConstituency() {
        return getCandidateConstituency().checkPoliticalPartyInConstituency(candidatePoliticalParty);
    }

    
    public void setTotalCandidateVR(int candidateVR) {
        this.totalCandidateVR = candidateVR;
    }

    /*
     * REQUIRES: votes received is >= 0
     * MODIFIES: this
     * EFFECTS: updates the total votes received for the candidate and return true if successful.
     */
    public boolean setTotalCandidateVR(String votesReceived) {
        try {
            int num = Integer.valueOf(votesReceived);
            
            if (num >= 0) {
                this.totalCandidateVR = num;
                return true;
            } else {
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // EFFECTS: returns a formatted string with candidate information
    public String getCandidateInfo() {
        return "Candidate info:\n"
                + "Candidate name: " + getCandidateName() + "\n"
                + "Candidate Political party: " + candidatePoliticalParty.getPoliticalPartyName() + "\n"
                + "Candidate constituency: " + candidateConstituency.getConstituencieName() + "\n"
                + "Candidate votes received: " + totalCandidateVR + "\n"
                + "Candidate winning status: " + winningStatus;
    }
    
    

}
