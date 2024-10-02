package model;
import java.util.ArrayList;
import java.util.List;

// Represents an election having an election name (year of election is part of name), total number of 
// registered voters, total votes received, list of constituencies, list of political parties, party
// with confidence (confidence is when a party receives a majority of confidence votes).
// 
public class Election {

    /*
     * REQUIRES: electionName has non-zero length
     * EFFECTS: name of election is set to electionName; total number of registered voters and total
     * votes received is set to 0, list of constituencies and list of political parties are empty lists,
     * party with confidence is not set to any party.
     */
    public Election(String electionName){
        // TODO: Initialization logic goes here
    }

    //getters
    public String getElectionName(){
        // TODO: Initialization logic goes here
        return null;
    }

    public int getTotalRegisteredVoters(){
        // TODO: Initialization logic goes here
        return 0;
    }

    public int getTotalElectionVotes(){
        // TODO: Initialization logic goes here
        return 0;
    }

}
