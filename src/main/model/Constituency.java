package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writeable;

// Represents a constituency having a constituency name, the Winning Candidate (if there's a clear winner)
// and listCandidates in the constituency.
public class Constituency implements Writeable {

    private String constituencyName; // constitutency name
    private Candidate constituencyWinner; // constitutency winner
    private List<Candidate> listCandidates; // list of candidates
    private List<PoliticalParty> listConstituencyPoliticalPartys; // list political partys in constitutency

    /*
     * REQUIRES: constituencieName has non-zero length
     * EFFECTS: name of constituency is set to constituencyName, constituencywinner
     * is null and listCandidates is empty
     */
    public Constituency(String constituencyName) {
        this.constituencyName = constituencyName;
        this.constituencyWinner = null;
        this.listCandidates = new ArrayList<>();
        this.listConstituencyPoliticalPartys = new ArrayList<>();
    }

    /*
     * REQUIRES: political party is initializes
     * MODIFIES: this
     * EFFECTS: adds political party to list of constituencys political partys
     */
    public void addTolistConstituencyPoliticalPartys(PoliticalParty politicalParty) {
        this.listConstituencyPoliticalPartys.add(politicalParty);
    }

    // getters
    public String getConstituencieName() {
        return constituencyName;
    }

    public Candidate getConstituencyWinner() {
        return constituencyWinner;
    }

    // setters
    public void setConstituencyWinner(Candidate winningCandidate) {
        this.constituencyWinner = winningCandidate;
    }

    public List<Candidate> getConstituencyCandidates() {
        return listCandidates;
    }

    public List<PoliticalParty> getConstituencyPoliticalPartys() {
        return listConstituencyPoliticalPartys;
    }

    /*
     * REQUIRES: EFFECTS: returns true if list of constitutency political partys
     * contains political party
     */
    public boolean checkPoliticalPartyInConstituency(PoliticalParty politicalParty) {
        return listConstituencyPoliticalPartys.contains(politicalParty);
    }

    /*
     * REQUIRES: Candidate is initialized
     * EFFECTS: gets the candidates political party and passes it to method that
     * checks if its already in constituency
     * if it is then it returns false, else it adds it to the list of constitutency
     * political partys
     * and returns true. Adds event log for adding political party to constituency.
     */
    public boolean addPoliticalPartyToConstituencyHelper(Candidate candidate) {
        PoliticalParty politicalParty = candidate.getCandidatePoliticalParty();
        if (checkPoliticalPartyInConstituency(politicalParty)) {
            return false;
        } else {
            listConstituencyPoliticalPartys.add(politicalParty);
            EventLog.getInstance()
                    .logEvent(new Event("Added Candidates Political Party "
                            + candidate.getCandidatePoliticalParty().getPoliticalPartyName() + " to constituency"
                            + candidate.getCandidateConstituency().getConstituencieName()));
            return true;
        }
    }

    /*
     * REQUIRES: candidate does not already exist in the election
     * MODIFIES: this
     * EFFECTS: adds the candidate to the constituency
     */
    public void addCandidateToConstituency(Candidate candidate) {
        listCandidates.add(candidate);
    }

    /*
     * MODIFIES: this
     * EFFECTS: sets the constituency winner as the candidate from the
     * getConstituencyWinner() method, or null
     * if that candidate is tied for the winner
     */
    public void setConstituencyWinnerHelper() {
        Candidate winningCandidate = getConstituencyWinnerHelper();
        if (winningCandidate != null && !checkWinningCandidateTie(winningCandidate)) {
            setConstituencyWinner(winningCandidate);
            winningCandidate.setElectionWinner();
            addConstituencyToWinningPolliticalPartyHelper(winningCandidate);
        } else {
            constituencyWinner = null;
        }
    }

    /*
     * REQUIRES: WinningCandidate
     * MODIFIES: this
     * EFFECTS: calls method to add constituency to the winning political partys
     * list of constituencys won
     */
    public void addConstituencyToWinningPolliticalPartyHelper(Candidate winningCandidate) {
        PoliticalParty winningParty = winningCandidate.getCandidatePoliticalParty();
        winningParty.addWinningConstituency(winningCandidate.getCandidateConstituency());
    }

    /*
     * EFFECTS: Returns the candidate with the most votes in the constituency, or
     * null, if no candidates in
     * constituency or have more than 0 votes
     */
    public Candidate getConstituencyWinnerHelper() {
        int currentVotes = 0;
        Candidate winningCandidate = null;
        for (Candidate i : listCandidates) {
            if (i.getTotalCandidateVR() > currentVotes) {
                currentVotes = i.getTotalCandidateVR();
                winningCandidate = i;
            }
        }
        return winningCandidate;
    }

    /*
     * REQUIRES: Winning candidate to be the candidate with the most votes
     * EFFECTS: returns true if there is another candidate tied for the most votes
     * in the constituency
     */
    public boolean checkWinningCandidateTie(Candidate winningCandidate) {
        for (Candidate i : listCandidates) {
            if (!i.equals(winningCandidate) && i.getTotalCandidateVR() == winningCandidate.getTotalCandidateVR()) {
                return true;
            }
        }
        return false;
    }

    /*
     * EFFECTS: puts constituency name, candidates, political partys and winner.
     * returns json object
     */
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("constituency name", constituencyName);
        json.put("constituency candidates", constituencyCandidatesToJson());
        json.put("constituency political partys", constituencyPoliticalPartysToJson());
        if (constituencyWinner != null) {
            json.put("constituency winner", constituencyWinner.getCandidateName());
        } else {
            json.put("constituency winner", JSONObject.NULL);
        }
        return json;
    }

    /*
     * EFFECTS: returns constituency candidates in this election as a JSON array
     */
    private JSONArray constituencyCandidatesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Candidate constituencyCandidate : listCandidates) {
            jsonArray.put(constituencyCandidate.getCandidateName());
        }
        return jsonArray;
    }

    /*
     * EFFECTS: returns constituencies political partys in this election as a JSON
     * array
     */
    private JSONArray constituencyPoliticalPartysToJson() {
        JSONArray jsonArray = new JSONArray();

        for (PoliticalParty constituencyPoliticalParty : listConstituencyPoliticalPartys) {
            jsonArray.put(constituencyPoliticalParty.getPoliticalPartyName());
        }
        return jsonArray;
    }

}
