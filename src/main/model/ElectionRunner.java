package model;

// Represents an election runner which can carry out the calculcation logic on a election
public class ElectionRunner {

    private Election election;                              // the election object
    private static final String ELECTION_TIE = "Tie";       // election tie
    private static final String WINNER = "Winner";          // tie in election
    private static final String PBOYCOTT = "Party Boycott"; // election is boycott by political partys
    private static final String VBOYCOTT = "Voter Boycott"; // election is boycott by voters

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
        calculateConstituencyWinningCandidate();
        calculatePoliticalPartyWinningCandidates();
        calculateElectionWinner();
        calculateTotalVotesCast();
    }

    /*
     * MODIFIES: this
     * EFFECTS: calculates the total votes cast and calls a setter method for the the election passing this value
     */
    public void calculateTotalVotesCast() {
        int totalVotes = 0;
        for (Candidate i: election.getListCandidates()) {
            totalVotes += i.getTotalCandidateVR();
        }
        election.setTotalElectionVR(totalVotes);
    } 

    /*
     * MODIFIES: this
     * EFFECTS: calls setConstituencyWinnerHelper() on each constituency in list Constituencys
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
     *          PBOYCOTT if noPOliticalPartyChecker is True, VBOYCOTT if no votes were cast, ELECTION_TIE if 
     *          the winning Political Partys are tied or WINNER if a political party received a plurality or majority.
     */
    public void calculateElectionWinner() {
        PoliticalParty currWinner = politicalPartyWinnerChecker();
        if (noPoliticalPartyChecker()) {
            election.setElectionStatus(PBOYCOTT);
        } else if (currWinner == null) {
            election.setElectionStatus(VBOYCOTT);
        } else if (electionTieChecker(currWinner)) {
            election.setElectionStatus(ELECTION_TIE);
        } else {
            election.setWinningParty(currWinner);
            election.setElectionStatus(WINNER);
        }
    }

    /*
     * EFFECTS: returns true if there are no political partys in list of political partys, otherwise false
     */
    public boolean noPoliticalPartyChecker() {
        return election.getListPoliticalParties().size() == 0;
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
