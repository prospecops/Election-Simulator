package model;

import org.json.JSONObject;

import persistence.writeable;

// Represents a candidate having a candidateName, political party affiliation,
// total votes recevied by the candidate and their winning status and constituency.
public class Candidate implements writeable {
    private String candidateName;                                       // candidatename
    private PoliticalParty candidatePoliticalParty;                     // political party
    private int totalCandidateVR;                                       // candidates votes received
    private String winningStatus;                                       // winning status
    private Constituency candidateConstituency;                         // candidate constitutency
    private static final String ELECTION_WINNER = "Winner";             // static for election winner
    private static final String ELECTION_NOT_WINNER = "Not Winner";     // static for not election winner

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

    public Candidate(String name, PoliticalParty party, Constituency constituency, int votes, String status) {
        this.candidateName = name;
        this. candidatePoliticalParty = party;
        this.candidateConstituency = constituency;
        this.totalCandidateVR = votes;
        this.winningStatus = status;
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

    // setters
    public void setElectionWinner() {
        this.winningStatus = ELECTION_WINNER;
    }

    public void setElectionNotWinner() {
        this.winningStatus = ELECTION_NOT_WINNER;
    }

    /*
     * EFFECTS: checks if candidate is present in constituency and returns true, else false
     */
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

    /*
     * EFFECTS: returns a formatted string with candidate information
     */
    public String getCandidateInfo() {
        return "Candidate info:\n"
                + "Candidate name: " + getCandidateName() + "\n"
                + "Candidate Political party: " + candidatePoliticalParty.getPoliticalPartyName() + "\n"
                + "Candidate constituency: " + candidateConstituency.getConstituencieName() + "\n"
                + "Candidate votes received: " + totalCandidateVR + "\n"
                + "Candidate winning status: " + winningStatus;
    }

    /*
     * EFFECTS: puts candidates name, constituency, political party, candidates votes received and winnign status
     *          returns a JSON object.
     */
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("candidate name", candidateName);
        json.put("constituency", candidateConstituency.getConstituencieName()); 
        json.put("political party", candidatePoliticalParty.getPoliticalPartyName());
        json.put("total candidate votes received", totalCandidateVR);
        json.put("winning status", winningStatus);
        return json;
    }
}
