package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writeable;

// Represents an election having an election name, total number of 
// registered voters, total votes received, list of constituencies, list of political parties, party
// with confidence (confidence is when a party receives a majority of confidence votes) and list of Candidates.
public class Election implements Writeable {
    private String electionName; // name of the election
    private int totalElectionVR; // total election votes received
    private List<Constituency> listConstituencies; // list of constituencies in election
    private List<PoliticalParty> listPoliticalParties; // list of political parties in election
    private List<Candidate> listElectionCandidates; // list of candidates in election
    private PoliticalParty winningPoliticalParty; // winning political party
    private String electionStatus; // Status of the election
    private static final String ELECTION_TIE = "Tie"; // election tie
    private static final String WINNER = "Winner"; // tie in election
    private static final String PENDING = "Pending"; // election is pending
    private static final String PBOYCOTT = "Party Boycott"; // election is boycott by political partys
    private static final String VBOYCOTT = "Voter Boycott"; // election is boycott by voters
    private static final String NOCONSTITUENCY = "No Constituency"; // There are no constituency in election
    private static final String NOCANDIDATES = "No Candidates"; // There are no candidates
    private static final String CONSTITUENCY_TIE = "All seat tied"; // election tie

    /*
     * REQUIRES: electionName has non-zero length
     * EFFECTS: name of election is set to electionName; total number of registered
     * voters and total
     * votes received is set to 0, list of constituencies and list of political
     * parties are empty lists,
     * party with confidence is not set to any party and list of candidates in
     * election is empty.
     */
    public Election(String electionName) {
        this.electionName = electionName;
        totalElectionVR = 0;
        listConstituencies = new ArrayList<>();
        listPoliticalParties = new ArrayList<>();
        listElectionCandidates = new ArrayList<>();
        electionStatus = PENDING;
        winningPoliticalParty = null;
    }

    // getters
    public String getElectionName() {
        return electionName;
    }

    public int getTotalElectionVR() {
        return totalElectionVR;
    }

    public List<Constituency> getListConstituencies() {
        return listConstituencies;
    }

    public List<PoliticalParty> getListPoliticalParties() {
        return listPoliticalParties;
    }

    public List<Candidate> getListCandidates() {
        return listElectionCandidates;
    }

    public PoliticalParty getWinningPoliticalParty() {
        return winningPoliticalParty;
    }

    public String getElectionStatus() {
        return this.electionStatus;
    }

    // setters
    public void setTotalElectionVR(int totalVotes) {
        totalElectionVR = totalVotes;
    }

    public void setElectionStatus(String electionStatus) {
        this.electionStatus = electionStatus;
    }

    public void setWinningParty(PoliticalParty winningPoliticalParty) {
        this.winningPoliticalParty = winningPoliticalParty;
    }

    /*
     * REQUIRES: constituency is initialized
     * MODIFIES: this
     * EFFECTS: adds constituency to list of constituency if another constituency
     * with the same name is not
     * already added and returns true, other returns false
     */
    public boolean addConstituency(Constituency constituency) {
        for (Constituency i : listConstituencies) {
            if (i.getConstituencieName().equals(constituency.getConstituencieName())) {
                return false;
            }
        }
        listConstituencies.add(constituency);
        return true;
    }

    /*
     * REQUIRES: political party is initialized
     * MODIFIES: this
     * EFFECTS: adds political party to list of political partys if another
     * political party with the
     * same name is not already added and returns true, otherwise returns false.
     * Adds event log for adding political
     * party to election.
     */
    public boolean addPoliticalParty(PoliticalParty politicalParty) {
        for (PoliticalParty p : listPoliticalParties) {
            if (p.getPoliticalPartyName().equals(politicalParty.getPoliticalPartyName())) {
                return false;
            }
        }
        listPoliticalParties.add(politicalParty);
        EventLog.getInstance().logEvent(new Event("Created and added Political Party "
                + politicalParty.getPoliticalPartyName() + " to election " + electionName));
        return true;
    }

    /*
     * REQUIRES: candidate is initialized
     * MODIFIES: this
     * EFFECTS: If checkCandidateSimilarNameExists is not true, adds candidate to
     * list of election candidates
     * calls helper functions to add candidate to constituency. adds event log for
     * adding the candidate to the election.
     */
    public boolean addCandidate(Candidate candidate) {
        if (checkCandidateSimilarNameExists(candidate)) {
            return false;
        } else {
            listElectionCandidates.add(candidate);
            EventLog.getInstance().logEvent(new Event(
                    "Created and added Candidate " + candidate.getCandidateName() + " to election " + electionName));

            candidate.getCandidateConstituency().addCandidateToConstituency(candidate);
            EventLog.getInstance().logEvent(new Event("Created and added Candidate " + candidate.getCandidateName()
                    + " to constituency " + candidate.getCandidateConstituency().getConstituencieName()));

            candidate.getCandidateConstituency().addPoliticalPartyToConstituencyHelper(candidate);

            candidate.getCandidatePoliticalParty().addCandidateToParty(candidate);
            EventLog.getInstance().logEvent(new Event("Created and added Candidate " + candidate.getCandidateName()
                    + " to PoliticalParty " + candidate.getCandidatePoliticalParty().getPoliticalPartyName()));
        }
        return true;
    }

    /*
     * REQUIRES: list constituencies contains constituency
     * MODIFIES: this
     * EFFECTS: removes constituency from listConstituency
     */
    public void removeConstituency(Constituency constituency) {
        listConstituencies.remove(constituency);
    }

    /*
     * REQUIRES: listPoliticalParties contains politicalParty
     * MODIFIES: this
     * EFFECTS: removes politicalParty from list of PoliticalParties
     */
    public void removePoliticalParty(PoliticalParty politicalParty) {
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
     * null if the specified index is invalid or not in range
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
     * null if the specified index is invalid or not in range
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
     * null if the specified index is invalid or not in range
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
     * EFFECTS: returns a list of the constituency names in the election with a
     * number at the beginning indicating their
     * index (e.g. ["0 - Kits", "1 - Point Grey"]) or empty list with message if no
     * constituencies added
     */
    public List<String> getListConstituenciesNames() {
        List<String> listConstituencieNames = new ArrayList<>();
        int counter = 0;

        for (Constituency i : getListConstituencies()) {
            listConstituencieNames.add(Integer.toString(counter) + " - " + i.getConstituencieName());
            counter++;
        }
        if (counter == 0) {
            listConstituencieNames.add("No constituency added to election");
        }
        return listConstituencieNames;
    }

    /*
     * EFFECTS: returns a list of the candidate names in the election with a number
     * at the beginning indicating
     * their index (e.g. ["0 - Truddeau", "1 - Poliviere"]) or empty list with
     * message if no candidate added
     */
    public List<String> getListCandidateNames() {
        List<String> listCandidateNames = new ArrayList<>();
        int counter = 0;

        for (Candidate i : getListCandidates()) {
            listCandidateNames.add(Integer.toString(counter) + " - " + i.getCandidateName());
            counter++;
        }
        if (counter == 0) {
            listCandidateNames.add("No candidate added to election");
        }
        return listCandidateNames;
    }

    /*
     * EFFECTS: returns a list of the political party names in the election with a
     * number at the beginning indicating
     * their index (e.g. ["0 - NDP", "1 - Liberal"]) or empty list with message if
     * no political party added
     */
    public List<String> getListPoliticalPartyNames() {
        List<String> listPoliticalPartyNames = new ArrayList<>();
        int counter = 0;

        for (PoliticalParty i : getListPoliticalParties()) {
            listPoliticalPartyNames.add(Integer.toString(counter) + " - " + i.getPoliticalPartyName());
            counter++;
        }
        if (counter == 0) {
            listPoliticalPartyNames.add("No political party added to election");
        }
        return listPoliticalPartyNames;
    }

    /*
     * EFFECTS: returns a list of the constituency names in the election with no
     * number at the beginning
     * indicating their index, or a a list with a message if no constituencys added
     */
    public List<String> getUnIndexedListConstituenciesNames() {
        List<String> listConstituencieNames = new ArrayList<>();

        for (Constituency i : getListConstituencies()) {
            listConstituencieNames.add(i.getConstituencieName());
        }
        if (listConstituencieNames.size() == 0) {
            listConstituencieNames.add("No constituency added to election");
        }
        return listConstituencieNames;
    }

    /*
     * EFFECTS: returns a list of the political party names in the election with no
     * number at the beginning
     * indicating their index, or a a list with a message if no political partys
     * added
     */
    public List<String> getUnIndexedListPoliticalPartyNames() {
        List<String> listPoliticalPartyNames = new ArrayList<>();

        for (PoliticalParty i : getListPoliticalParties()) {
            listPoliticalPartyNames.add(i.getPoliticalPartyName());
        }
        if (listPoliticalPartyNames.size() == 0) {
            listPoliticalPartyNames.add("No political party added to election");
        }
        return listPoliticalPartyNames;
    }

    /*
     * EFFECTS: returns a list of the condidate names in the election with no number
     * at the beginning
     * indicating their index, or a a list with a message if no candidates added
     */
    public List<String> getUnIndexedListCandidateNames() {
        List<String> listCandidateNames = new ArrayList<>();

        for (Candidate i : getListCandidates()) {
            listCandidateNames.add(i.getCandidateName());
        }
        if (listCandidateNames.size() == 0) {
            listCandidateNames.add("No candidate added to election");
        }
        return listCandidateNames;
    }

    /*
     * REQUIRES: requires candidate is initialized
     * EFFECTS: return true is candidate with the same name exists in
     * listElectionCandidates
     */
    public boolean checkCandidateSimilarNameExists(Candidate candidate) {
        for (Candidate c : listElectionCandidates) {
            if (c.getCandidateName().equals(candidate.getCandidateName())) {
                return true;
            }
        }
        return false;
    }

    /*
     * REQUIRES: votes received is string
     * EFFECTS: returns the quantity of votes if the votesReceived is a valid string
     * representation of an integer
     */
    public Integer checkValidVotesReceivedQuantity(String votesReceived) {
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

    /*
     * EFFECTS: returns a detailed message based on the election status
     */
    public String winningPartyGetter() {
        if (electionStatus == ELECTION_TIE) {
            return "There was a tie in the election, no winner";
        } else if (electionStatus == PBOYCOTT) {
            return "The election was boycott by Political partys (no political partys in election)";
        } else if (electionStatus == CONSTITUENCY_TIE) {
            return "All constituencys were tied";
        } else if (electionStatus == VBOYCOTT) {
            return "The election was boycott by Voters (no votes were cast)";
        } else if (electionStatus == NOCANDIDATES) {
            return "There were no candidates in the election, winner undetermined";
        } else if (electionStatus == NOCONSTITUENCY) {
            return "There were no constituencys in the election, winner undetermined";
        } else if (electionStatus == WINNER) {
            return winningPoliticalParty.getPoliticalPartyName()
                    + " won the most constituencys "
                    + Integer.toString(winningPoliticalParty.getNumWinningCandidates())
                    + " out of "
                    + Integer.toString(listConstituencies.size());
        } else {
            return "there was a critical error if you see this message";
        }
    }

    /*
     * EFFECTS: returns a detailed info card with election details
     */
    public String getElectionResults() {
        return "Election info:\n"
                + "Election name: " + electionName + "\n"
                + "Winning Party: " + winningPartyGetter() + "\n"
                + "Political Partys: " + getUnIndexedListPoliticalPartyNames() + "\n"
                + "Constituencys: " + getUnIndexedListConstituenciesNames() + "\n"
                + "Candidates: " + getUnIndexedListCandidateNames() + "\n"
                + "Total votes Cast: " + Integer.toString(totalElectionVR) + "\n";
    }

    /*
     * EFFECTS: puts the election name, votes received, election status,
     * constituencies, political partys
     * candidates and winning political party. returns json object
     */
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("election name", electionName);
        json.put("total election votes received", totalElectionVR);
        json.put("election status", electionStatus);
        json.put("constituencies", constituenciesToJson());
        json.put("political partys", politicalPartysToJson());
        json.put("candidates", candidatesToJson());
        if (winningPoliticalParty != null) {
            json.put("winning political party", winningPoliticalParty.getPoliticalPartyName());
        } else {
            json.put("winning political party", JSONObject.NULL);
        }

        return json;
    }

    /*
     * EFFECTS: returns constituencies in this simulation as a JSON array
     */
    private JSONArray constituenciesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Constituency constituency : listConstituencies) {
            jsonArray.put(constituency.toJson());
        }
        return jsonArray;
    }

    /*
     * EFFECTS: returns political partys in this simulation as a JSON array
     */
    private JSONArray politicalPartysToJson() {
        JSONArray jsonArray = new JSONArray();

        for (PoliticalParty politicalParty : listPoliticalParties) {
            jsonArray.put(politicalParty.toJson());
        }
        return jsonArray;
    }

    /*
     * EFFECTS: returns candidates in this simulation as a JSON array
     */
    private JSONArray candidatesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Candidate candidate : listElectionCandidates) {
            jsonArray.put(candidate.toJson());
        }
        return jsonArray;
    }
}
