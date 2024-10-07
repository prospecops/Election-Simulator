package model.interfaces;

import java.util.List;

import model.PoliticalParty;

public interface PoliticalPartyManager {
    /*
     * REQUIRES: PoliticalParty is initialized 
     * MODIFIES: this
     * EFFECTS: adds politicalParty to list of politicalParties
     */
    void addPoliticalParty(PoliticalParty politicalParty);

    /*
     * REQUIRES: politicalParty is initialized 
     * MODIFIES: this
     * EFFECTS: removes politicalParty from list of politicalParties
     */
    void removePoliticalParties(PoliticalParty politicalParty);

    /*
     * EFFECTS: returns list of candidates
     */
    List<PoliticalParty> getListPoliticalParties();

}
