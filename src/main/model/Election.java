package model;
import java.util.ArrayList;
import java.util.List;

import model.interfaces.CandidateManager;
import model.interfaces.ConstituencyManager;
import model.interfaces.PoliticalPartyManager;

// Represents an election having an election name (year of election is part of name), total number of 
// registered voters, total votes received, list of constituencies, list of political parties, party
// with confidence (confidence is when a party receives a majority of confidence votes) and list of Candidates.
// 
public class Election implements CandidateManager, PoliticalPartyManager, ConstituencyManager{
    private String electionName;                            // name of the election
    private int totalElectionRV;                            // total election registered voters
    private int totalElectionVR;                            // total election votes received
    private List<Constituency> listConstituencies;          // list of constituencies in election
    private List<PoliticalParty> listPoliticalParties;      // list of political parties in election
    private PoliticalParty partyWithConfidence;             // political party with confidence in election
    private List<Candidate> listElectionCandidates;         // list of candidates in election


    /*
     * REQUIRES: electionName has non-zero length
     * EFFECTS: name of election is set to electionName; total number of registered voters and total
     * votes received is set to 0, list of constituencies and list of political parties are empty lists,
     * party with confidence is not set to any party and list of candidates in election is empty.
     */
    public Election(String electionName){
        this.electionName = electionName;
        totalElectionRV = 0;
        totalElectionVR = 0;
        listConstituencies = new ArrayList<>();
        listPoliticalParties = new ArrayList<>();
        partyWithConfidence = null;
        listElectionCandidates = new ArrayList<>();
    }

    /*
     * REQUIRES: an election that has been initialized
     * EFFECTS: returns a list of political parties with the number of winning
     * candidates in each party.
     */
    public List<String> numPoliticalPartiesWinners() {
        return null;
    }
    
    //getters
    public String getElectionName(){
        return electionName;
    }
    
    public int getTotalRegisteredVoters(){
        return totalElectionRV;
    }
    
    public int getTotalElectionVotes(){
        return totalElectionVR;
    }
    
    public PoliticalParty getPoliticalPartyWithConfidence(){
        // TODO: Initialization logic goes here
        return null;   
    }
    
    public void setPoliticalPartyWithConfidence(PoliticalParty partyWithConfidence){
        // TODO: Initialization logic goes here
    }
    
    /*
    * REQUIRES: constituency is initialized, listConstituencies does not contain constituencie with same name
    * MODIFIES: this
    * EFFECTS: adds constituency to list of constituency and return true if successful
    */
    @Override
    public boolean addConstituency(Constituency Constituency){
        for (Constituency i: listConstituencies){
            if (i.getConstituencieName().equals(Constituency.getConstituencieName())){
                return false;
            }
        } 
        listConstituencies.add(Constituency);
        return true;
    }
    
    
    /*
    * REQUIRES: list constituencies contains constituency
    * MODIFIES: this
    * EFFECTS: removes constituency from listConstituency
    */
    @Override
    public void removeConstituency(Constituency constituency){
        listConstituencies.remove(constituency);
    }
    

    /*
     * REQUIRES: Index is valid string representation of an interger >= 0
     * EFFECTS: returns the constituency at the specified index or Null if the specified index is invalid or not in range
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
    

    @Override
    public List<Constituency> getListConstituencies(){
        return listConstituencies;
    }

    /*
     * EFFECTS: returns a list of the constituency names in the election with a number at the beginning indicating their index.
     */
    public List<String> getListConstituenciesNames(){
        List<String> listConstituencieNames = new ArrayList<>();
        int counter = 0;

        for (Constituency i: getListConstituencies()){
            listConstituencieNames.add( Integer.toString(counter) + " - " + i.getConstituencieName());
            counter++;
        }
        return listConstituencieNames;
    }

    /*
    * REQUIRES: political party is initialized, listpolitical partys does not contain political party with same name
    * MODIFIES: this
    * EFFECTS: adds political party to list of political partys and returns true if successful
    */
    @Override
    public boolean addPoliticalParty(PoliticalParty politicalParty) {
        for (PoliticalParty p : listPoliticalParties) {
            if (p.getPoliticalPartyName().equals(politicalParty.getPoliticalPartyName())) {
                return false;
            }
        }
        listPoliticalParties.add(politicalParty);
        return true;
    }

    
    /*
    * REQUIRES: listPoliticalParties contains politicalParty
    * MODIFIES: this
    * EFFECTS: removes politicalParty from list of PoliticalParties
    */
    @Override
    public void removePoliticalParty(PoliticalParty politicalParty){
        listPoliticalParties.remove(politicalParty);
    }

    /*
     * REQUIRES: Index is valid string representation of an interger >= 0
     * EFFECTS: returns the political party at the specified index or Null if the specified index is invalid or not in range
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
     * EFFECTS: returns list of candidates
     */
    @Override
    public List<PoliticalParty> getListPoliticalParties(){
        return listPoliticalParties;
    }
    

    /*
     * EFFECTS: returns a list of the Political Party names in the election with a number at the beginning indicating their index.
     */
    public List<String> getListPoliticalPartyNames(){
        List<String> listPoliticalPartyNames = new ArrayList<>();
        int counter = 0;

        for (PoliticalParty i: getListPoliticalParties()){
            listPoliticalPartyNames.add( Integer.toString(counter) + " - " + i.getPoliticalPartyName());
            counter++;
        }
        return listPoliticalPartyNames;
    }
    
    /*
    * REQUIRES: candidate is initialized, listcandidates does not contain candidate with same name
    * MODIFIES: this
    * EFFECTS: adds candidate to list of candidates and returns true if successful
    */
    @Override
    public boolean addCandidate(Candidate candidate) {
        if (addCandidateHelper(candidate)){
            return false;
        } else {
        listElectionCandidates.add(candidate);
        candidate.getCandidateConstituency().addCandidateConstituency(candidate);
        candidate.getCandidateConstituency().addPoliticalPartyToConstituencyHelper(candidate);
        } return true; 
    }

    /*
     * REQUIRES: requires candidate is initialized
     * EFFECTS: return true is candidate with the same name exists in listElectionCandidates
     */
    public boolean addCandidateHelper(Candidate candidate){
        for (Candidate c : listElectionCandidates) {
            if (c.getCandidateName().equals(candidate.getCandidateName())) {
                return true; 
            }
        } return false;
    }

    
    /*
    * REQUIRES: listCandidates contains candidate
    * MODIFIES: this
    * EFFECTS: removes candidate from listCandidates
    */
    @Override
    public void removeCandidate(Candidate candidate) {
        listElectionCandidates.remove(candidate);
    }

    /*
     * REQUIRES: Index is valid string representation of an interger >= 0
     * EFFECTS: returns the candidate at the specified index or Null if the specified index is invalid or not in range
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
    * EFFECTS: returns list of candidates
    */
    @Override
    public List<Candidate> getListCandidates() {
        return listElectionCandidates;
    }

    /*
     * EFFECTS: returns a list of the candidates names in the election with a number at the beginning indicating their index.
     */
    public List<String> getListCandidateNames(){
        List<String> listCandidateNames = new ArrayList<>();
        int counter = 0;

        for (Candidate i: getListCandidates()){
            listCandidateNames.add( Integer.toString(counter) + " - " + i.getCandidateName());
            counter++;
        }
        return listCandidateNames;
    }
    
        /*
     * REQUIRES: votes received is >= 0
     * MODIFIES: this
     * EFFECTS: updates the total votes received for the candidate and return true if successful.
     */
    public Integer checkTotalCandidateVR(String votesReceived){
        try {
            int num = Integer.valueOf(votesReceived);
            
            if (num >= 0) {
                return num;
            } else {
                return null;
            }
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
