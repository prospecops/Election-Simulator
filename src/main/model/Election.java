package model;
import java.util.ArrayList;
import java.util.List;

// Represents an election having an election name, total number of 
// registered voters, total votes received, list of constituencies, list of political parties, party
// with confidence (confidence is when a party receives a majority of confidence votes) and list of Candidates.
// 
public class Election {
    private String electionName;                            // name of the election
    private int totalElectionVR;                            // total election votes received
    private List<Constituency> listConstituencies;          // list of constituencies in election
    private List<PoliticalParty> listPoliticalParties;      // list of political parties in election
    private List<Candidate> listElectionCandidates;         // list of candidates in election
    private PoliticalParty winningPoliticalParty;           // winning political party
    private String electionStatus;                          // Status of the election
    private static final String ELECTION_TIE = "Tie";       // election tie
    private static final String WINNER = "Winner";          // tie in election
    private static final String PENDING = "Pending";        // election is pending
    private static final String PBOYCOTT = "Party Boycott"; // election is boycott by political partys
    private static final String VBOYCOTT = "Voter Boycott"; // election is boycott by voters
    
    
    /*
    * REQUIRES: electionName has non-zero length
    * EFFECTS: name of election is set to electionName; total number of registered voters and total
    *          votes received is set to 0, list of constituencies and list of political parties are empty lists,
    *          party with confidence is not set to any party and list of candidates in election is empty.
    */
    public Election(String electionName){
        this.electionName = electionName;
        totalElectionVR = 0;
        listConstituencies = new ArrayList<>();
        listPoliticalParties = new ArrayList<>();
        listElectionCandidates = new ArrayList<>();
        electionStatus = PENDING;
        winningPoliticalParty = null;
    }
    
    //getters
    public String getElectionName(){
        return electionName;
    }
    
    public int getTotalElectionVR(){
        return totalElectionVR;
    }

    public List<Constituency> getListConstituencies(){
        return listConstituencies;
    }
    
    public List<PoliticalParty> getListPoliticalParties(){
        return listPoliticalParties;
    }

    public List<Candidate> getListCandidates() {
        return listElectionCandidates;
    }
    
    public PoliticalParty getWinningPoliticalParty(){
        return winningPoliticalParty;
    }

    public String getElectionStatus(){
        return this.electionStatus;
    }

    //setters
    public void setTotalElectionVR(int totalVotes){
        totalElectionVR = totalVotes;
    }

    public void setElectionStatus(String electionStatus){
        this.electionStatus = electionStatus;
    }
    
    public void setwinningParty(PoliticalParty winningPoliticalParty){
        this.winningPoliticalParty = winningPoliticalParty;
    }
    /*
    * REQUIRES: constituency is initialized
    * MODIFIES: this
    * EFFECTS: adds constituency to list of constituency if another constituency with the same name is not
    *          already added and returns true, other returns false
    */
    public boolean addConstituency(Constituency Constituency){
        return false;
    }
    
    /*
    * REQUIRES: political party is initialized
    * MODIFIES: this
    * EFFECTS: adds political party to list of political partys if another political party with the
    *          same name is not already added and returns true, otherwise returns false
    */
    public boolean addPoliticalParty(PoliticalParty politicalParty) {
        return false;
    }

    /*
    * REQUIRES: candidate is initialized
    * MODIFIES: this
    * EFFECTS: If checkCandidateSimilarNameExists is not true, adds candidate to list of election candidates
    *          calls helper functions to add candidate to constituency
    */
    public boolean addCandidate(Candidate candidate) {
        return false; 
    }
    
    /*
    * REQUIRES: list constituencies contains constituency
    * MODIFIES: this
    * EFFECTS: removes constituency from listConstituency
    */
    public void removeConstituency(Constituency constituency){
        listConstituencies.remove(constituency);
    }
    
    /*
    * REQUIRES: listPoliticalParties contains politicalParty
    * MODIFIES: this
    * EFFECTS: removes politicalParty from list of PoliticalParties
    */
    public void removePoliticalParty(PoliticalParty politicalParty){
        listPoliticalParties.remove(politicalParty);
    }
    
    /*
    * REQUIRES: listCandidates contains candidate
    * MODIFIES: this
    * EFFECTS: removes candidate from listCandidates
    */
    public void removeCandidate(Candidate candidate) {
        listElectionCandidates.remove(candidate);
    }
    
    /*
    * REQUIRES: Index is valid string representation of an interger >= 0
    * EFFECTS: returns the constituency at the specified index or 
    *           null if the specified index is invalid or not in range
    */
    public Constituency getConstituencyByIndex(String index) {
        try {
            int num = Integer.valueOf(index); 
            
            
            if (num >= 0 && num < listConstituencies.size()) {
                return listConstituencies.get(num); 
            } else {
                return null;
            }
        } catch (NumberFormatException e) {
            return null; 
        }
    }
    
    /*
    * REQUIRES: Index is valid string representation of an interger >= 0
    * EFFECTS: returns the political party at the specified index or
    *           null if the specified index is invalid or not in range
    */
    public PoliticalParty getPoliticalPartyByIndex(String index) {
        try {
            int num = Integer.valueOf(index); 
            
            if (num >= 0 && num < listPoliticalParties.size()) {
                return listPoliticalParties.get(num); 
            } else {
                return null;
            }
        } catch (NumberFormatException e) {
            return null; 
        }
    }
    
    /*
    * REQUIRES: Index is valid string representation of an interger >= 0
    * EFFECTS: returns the candidate at the specified index or
    *          null if the specified index is invalid or not in range
    */
    public Candidate getCandidateByIndex(String index) {
        try {
            int num = Integer.valueOf(index);
            
            if (num >= 0 && num < listElectionCandidates.size()) {
                return listElectionCandidates.get(num);
            } else {
                return null;
            }
        } catch (NumberFormatException e) {
            return null;
        }
    }
    
    /*
    * EFFECTS: returns a list of the constituency names in the election with a number at the beginning indicating their
    *          index (e.g. ["0 - Kits", "1 - Point Grey"]) or empty list with message if no constituencies added
    */
    public List<String> getListConstituenciesNames(){
        return null;
    }
    
    
    /*
    * EFFECTS: returns a list of the candidate names in the election with a number at the beginning indicating 
    *          their index (e.g. ["0 - Truddeau", "1 - Poliviere"]) or empty list with message if no candidate added
    */
    public List<String> getListCandidateNames(){
        return null;
    }
    
    /*
    * EFFECTS: returns a list of the political party names in the election with a number at the beginning indicating 
    *          their index (e.g. ["0 - NDP", "1 - Liberal"]) or empty list with message if no political party added
    */
    public List<String> getListPoliticalPartyNames(){
        return null;
    }
    
    /*
    * EFFECTS: returns a list of the constituency names in the election with no number at the beginning
    *           indicating their index, or a a list with a message if no constituencys added
    */
    public List<String> getUnIndexedListConstituenciesNames(){
        return null;
    }
    
    /*
    * EFFECTS: returns a list of the political party names in the election with no number at the beginning
    *           indicating their index, or a a list with a message if no political partys added
    */
    public List<String> getUnIndexedListPoliticalPartyNames(){
        return null;
    }

    /*
    * EFFECTS: returns a list of the condidate names in the election with no number at the beginning
    *           indicating their index, or a a list with a message if no candidates added
    */
    public List<String> getUnIndexedListCandidateNames(){
        return null;
    }
    
    /*
     * REQUIRES: requires candidate is initialized
     * EFFECTS: return true is candidate with the same name exists in listElectionCandidates
     */
    public boolean checkCandidateSimilarNameExists(Candidate candidate){
        return false;
    }

    /*
     * REQUIRES: votes received is string
     * EFFECTS: returns the quantity of votes if the votesReceived is a valid string representation of an integer
     */
    public Integer checkValidVotesReceivedQuantity(String votesReceived){
        return null;
    }

    /*
     * EFFECTS: returns a detailed message based on the election status
     */
    public String winningPartyGetter(){
        return null;
    }

    /*
     * EFFECTS: returns a detailed info card with election details
     */
    public String getElectionResults(){
        return null;

}
