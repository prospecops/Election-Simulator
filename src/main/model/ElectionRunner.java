package model;

// Represents an election runner which can carry out the calculcation logic on a election
public class ElectionRunner {

    private Election election;                                      // the election object
    private static final String ELECTION_TIE = "Tie";               // election tie
    private static final String CONSTITUENCY_TIE = "All seat tied"; // election tie
    private static final String WINNER = "Winner";                  // tie in election
    private static final String PBOYCOTT = "Party Boycott";         // election is boycott by political partys
    private static final String VBOYCOTT = "Voter Boycott";         // election is boycott by voters
    private static final String NOCONSTITUENCY = "No Constituency"; // There are no constituencys
    private static final String NOCANDIDATES = "No Candidates";     // There are no candidates


    /*
     * REQUIRES: an election that has been initialized
     * EFFECTS: sets the election to election
     */
    public ElectionRunner(Election election) {
        this.election = election;
    }

    //getters
    public Election getElection() {
        return this.election;
    }

    /*
     * MODIFIES: this
     * EFFECTS: calls methods which calculate the constituency winner, the political parties winning
     *          candidates the election winner and the total votes cast in the election
     */
    public void runElection() {
        resetElectionState();
        calculateConstituencyWinningCandidate();
        calculatePoliticalPartyWinningCandidates();
        calculateTotalVotesCast();
        calculateElectionWinner();
    }

    /*
     * MODIFIES: this
     * Effects: resets the candidates, political parties and constituencies to their state before runElection was called
     */
    public void resetElectionState() {
        for (PoliticalParty party: election.getListPoliticalParties()) {
            party.clearConstituencysWon();
            party.setNumWinningCandidates(0);
            party.setTotalPartyVR(0);
        }
    
        for (Constituency constituency : election.getListConstituencies()) {
            constituency.setConstituencyWinner(null);;
        }

        for (Candidate candidate: election.getListCandidates()) {
            candidate.setElectionNotWinner();
        }
    
        // election.setTotalElectionVR(0);
    
        election.setElectionStatus("Pending");
        election.setWinningParty(null);
    }


    /*
     * MODIFIES: this
     * EFFECTS: calculates the total votes cast and calls a setter method for the the election passing this value
     */
    public void calculateTotalVotesCast() {
        for (PoliticalParty party : election.getListPoliticalParties()) {
            party.setTotalPartyVR(0);
        }
        
        int totalVotes = 0;
        for (Candidate i: election.getListCandidates()) {
            int candidateVotes = i.getTotalCandidateVR();
            totalVotes += candidateVotes;
            i.getCandidatePoliticalParty().increaseTotalPartyVR(candidateVotes);
        }
        election.setTotalElectionVR(totalVotes);
    } 

    /*
     * MODIFIES: this
     * EFFECTS: calls setConstituencyWinnerHelper() on each constituency in list Constituencys and clears lsit of 
     * constituencys won first from list of political parts list of constituencies
     */
    public void calculateConstituencyWinningCandidate() {
        for (Constituency i: election.getListConstituencies()) {
            i.setConstituencyWinnerHelper();
        }
    }

     /*
     * MODIFIES: this
     * EFFECTS: calls method to have each political party calculate the total number of their winning candidates
     */
    public void calculatePoliticalPartyWinningCandidates() {
        for (PoliticalParty i: election.getListPoliticalParties()) {
            i.setNumWinningCandidates();
        }
    }

    /*
     * MODIFIES: this
     * EFFECTS: sets the winner of the political party if there is a winner or null and set election status to
     *          PBOYCOTT if noPoliticalPartyChecker is True, VBOYCOTT if no votes were cast, ELECTION_TIE if 
     *          the winning Political Partys are tied or WINNER if a political party received a plurality or majority.
     */
    public void calculateElectionWinner() {
        PoliticalParty currWinner = politicalPartyWinnerChecker();
    
        if (election.getListPoliticalParties().size() == 0) {
            election.setElectionStatus(PBOYCOTT);
        } else if (election.getListConstituencies().size() == 0) {
            election.setElectionStatus(NOCONSTITUENCY);
        } else if (election.getListCandidates().size() == 0) {
            election.setElectionStatus(NOCANDIDATES);
        } else if (currWinner == null) {
            if (election.getTotalElectionVR() > 0) {
                election.setElectionStatus(CONSTITUENCY_TIE);
            } else {
                election.setElectionStatus(VBOYCOTT);
            }
        } else if (electionTieChecker(currWinner)) {
            election.setElectionStatus(ELECTION_TIE);
        } else {
            election.setWinningParty(currWinner);
            election.setElectionStatus(WINNER);
        }
    }
    

    /*
     * EFFECTS: returns the first political party that won the most constituencys, otherwise null
     */
    public PoliticalParty politicalPartyWinnerChecker() {
        PoliticalParty currWinner = null;
        int constituenciesWon = 0;
        for (PoliticalParty i: election.getListPoliticalParties()) {
            if (i.getNumWinningCandidates() > constituenciesWon) {
                currWinner = i;
                constituenciesWon = i.getNumWinningCandidates();
            }
        } 
        return currWinner;
    }

    /*
    * REQUIRES: winningPoliticalParty is not null
    * EFFECTS: returns true if the winningPoliticalParty is tied for the most constituencies won
    * with another political party (that is not the same as it), otherwise returns false
    */
    public boolean electionTieChecker(PoliticalParty winningPoliticalParty) {
        for (PoliticalParty i : election.getListPoliticalParties()) {
            if (winningPoliticalParty.getNumWinningCandidates() == i.getNumWinningCandidates() 
                    && i != winningPoliticalParty) {
                return true;
            }
        }
        return false;
    }

}
