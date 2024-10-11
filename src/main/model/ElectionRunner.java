package model;

// Represents an election runner which can carry out the calculcation logic for runing the election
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
    public ElectionRunner (Election election){
        this.election = election;
    }

    /*
     * MODIFIES: this
     * EFFECTS: calls the methods which calculate the constituency winner, the political parties winning candidates and the election winners
     */
    public void runElection(){

    }

    /*
     * MODIFIES: this
     * EFFECTS: calculates the total votes cast in the election
     */
    public void calculateTotalVotesCast(){

    } 

    /*
     * MODIFIES: this
     * EFFECTS: calls setConstituencyWinnerHelper() on each constituency in list Constituencys
     */
    public void calculateConstituencyWinningCandidate(){

    }

     /*
     * MODIFIES: this
     * EFFECTS: calls method to have each political party calculate the total number of their winning candidates
     */
    public void calculatePoliticalPartyWinningCandidates(){

    }

    /*
     * MODIFIES: this
     * EFFECTS: sets the winner of the political party if there is a winner or null and set election status 
     * to PBOYCOTT if noPOliticalPartyChecker is True, VBOYCOTT if no votes were cast, ELECTION_TIE if the winning
     * Political Partys are tied or WINNER if a political party received a plurality or majority.
     */
    public void calculateElectionWinner(){

    }

    /*
     * EFFECTS: returns true if there are no political partys in list of political partys, otherwise false
     */
    public boolean noPoliticalPartyChecker(){
        return election.getListPoliticalParties().size() == 0;
    }

    /*
     * EFFECTS: returns the first political party that won the most constituencys, otherwise null
     */
    public PoliticalParty politicalPartyWinnerChecker(){
        return null;
    }


    /*
     * REQUIRES: winningPoliticalParty is not null
     * EFFECTS: returns true if the winningPoliticalParty is tied for the most constituencys won
     * with another political party (that is not the same as it), otherwise returns false
     */
    public boolean electionTieChecker(PoliticalParty winningPoliticalParty){
        return false;
    }
}
