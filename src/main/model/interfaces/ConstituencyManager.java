package model.interfaces;

import java.util.List;

import model.Constituency;

public interface ConstituencyManager {
    /*
    * REQUIRES: constituency is initialized, listConstituencies does not contain constituencie.
    * MODIFIES: this
    * EFFECTS: adds constituency to list of constituency 
    */
    void addConstituency(Constituency Constituency);

    /*
    * REQUIRES: list constituencys contains constituency
    * MODIFIES: this
    * EFFECTS: removes constituency from listConstituency
    */
    void removeConstituency(Constituency Constituency);

    /*
     * EFFECTS: returns list of Constituencys
     */
    List<Constituency> getListConstituencys();

}
