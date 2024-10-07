package model.interfaces;

import java.util.List;

import model.Constituency;

public interface ConstituencyManager {
    /*
    * REQUIRES: constituency is initialized, listConstituencies does not contain constituency.
    * MODIFIES: this
    * EFFECTS: adds constituency to list of constituencies 
    */
    void addConstituency(Constituency Constituency);

    /*
    * REQUIRES: list constituencies contains constituency
    * MODIFIES: this
    * EFFECTS: removes constituency from list of constituencies
    */
    void removeConstituency(Constituency Constituency);

    /*
     * EFFECTS: returns list of constituencies
     */
    List<Constituency> getListConstituencies();

}
