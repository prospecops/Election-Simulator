package model;

import java.util.List;

// Represents a constituency having a constituency name, geographic region
// list of registered voters, returning officer for the constituency, total
// votes received in the constituencie, list of candidates, winner of the constituencie.
public class Constituency {

    String constituencyName;
    String geographicRegion;
    Candidate constituencyWinner;
    /*
     * REQUIRES: constituencieName has non-zero length
     * EFFECTS: name of constituencie is set to constituencieName, geographic region
     * is not set to any region, returning officer is not set to any returning officer,
     * total votes received in constituencie is set to 0, list of candidates is empty and
     * winner of the constituencie is not set to any winner.
     */
     public Constituency(String constituencyName){
        this.constituencyName = constituencyName;
     }

     //getters
     public String getConstituencieName(){
        return constituencyName;
     }

}
