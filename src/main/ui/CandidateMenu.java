package ui;

import model.Candidate;
import model.Constituency;
import model.Election;
import model.PoliticalParty;

import java.util.Scanner;

public class CandidateMenu {
    private Election currElection;
    private Scanner input;

    public CandidateMenu(Election currElection, Scanner input) {
        this.currElection = currElection;
        this.input = input;
    }

    // Displays the "Configure Candidates Menu" options
    public void displayConfigureCandidatesMenu() {
        boolean keepGoing = true;

        while (keepGoing) {
            System.out.println("\nConfigure Candidates Menu, Please select from the following options:");
            System.out.println("\ta -> add a candidate");
            System.out.println("\tv -> view the candidates");
            System.out.println("\ti -> view the candidates info");
            System.out.println("\tb -> go back to the configure elections menu");

            String userInput = input.nextLine().toLowerCase().trim();

            if (userInput.equals("b")) {
                keepGoing = false; // Exit the menu
            } else {
                processMenuInput(userInput);
            }
        }
    }

    // Processes the user's input for the "Configure Candidates Menu"
    private void processMenuInput(String userInput) {
        if (userInput.equals("a")) {
            addCandidate();
        } else if (userInput.equals("v")) {
            viewCandidates();
        } else if (userInput.equals("i")) {
            viewCandidatesInfo();
        } else {
            System.out.println("Selection not valid...");
        }
    }

    // MODIFIES: this
    // EFFECTS: adds a candidate to the current election
    public void addCandidate() {
        boolean keepGoing = true;

        while (keepGoing) {
            String candidateName = getCandidateName();
            if (candidateName == null) {
                return;
            }

            PoliticalParty selectedPoliticalParty = selectPoliticalParty();
            if (selectedPoliticalParty == null) {
                return;
            }

            Constituency selectedConstituency = selectConstituency();
            if (selectedConstituency == null) {
                return;
            }

            Integer votesReceived = candidatesVotesReceived();
            if (votesReceived == null) {
                System.out.println("Invalid votes. Try again.");
                return;
            }

            createAndAddCandidate(candidateName, selectedPoliticalParty, selectedConstituency, votesReceived);
            keepGoing = false;
        }
    }

    private String getCandidateName() {
        System.out.println("\tb -> go back to the election menu");
        System.out.println("\tEnter the name of the candidate you would like to create for election "
                + currElection.getElectionName());
        String candidateName = input.nextLine().trim();

        if (candidateName.equalsIgnoreCase("b")) {
            return null;
        }
        return candidateName;
    }

    private void createAndAddCandidate(String candidateName, PoliticalParty selectedPoliticalParty,
                                       Constituency selectedConstituency, Integer votesReceived) {
        Candidate newCandidate = new Candidate(candidateName, selectedPoliticalParty, selectedConstituency);
        addCandidateHelper(newCandidate);
        newCandidate.setTotalCandidateVR(votesReceived);
    }

    // EFFECTS: selects a political party for the candidate
    private PoliticalParty selectPoliticalParty() {
        PoliticalPartyMenu politicalPartyMenu = new PoliticalPartyMenu(currElection, input);
        return politicalPartyMenu.selectPoliticalParty();
    }

    // EFFECTS: selects a constituency for the candidate
    private Constituency selectConstituency() {
        ConstituencyMenu constituencyMenu = new ConstituencyMenu(currElection, input);
        return constituencyMenu.selectConstituency();
    }

    // EFFECTS: returns the valid number of votes received for the candidate, or null if invalid
    private Integer candidatesVotesReceived() {
        VotingMenu votingMenu = new VotingMenu(currElection, input);
        return votingMenu.displayVotingMenu();
    }

    // MODIFIES: this
    // EFFECTS: adds the candidate to the election
    private void addCandidateHelper(Candidate newCandidate) {
        if (newCandidate.checkPartyPresenseInConstituency()) {
            System.out.println("Political party " + newCandidate.getCandidatePoliticalParty()
                    .getPoliticalPartyName() + " already has candidate in constituency");
        } else if (currElection.addCandidate(newCandidate)) {
            System.out.println("You have created candidate " + newCandidate.getCandidateName());
        } else {
            System.out.println("The candidate " + newCandidate.getCandidateName()
                    + " already exists in " + currElection.getElectionName());
        }

        System.out.println(currElection.getListCandidateNames());
    }

    // EFFECTS: displays the list of candidates in the current election
    public void viewCandidates() {
        System.out.println(currElection.getListCandidateNames());
    }

    // EFFECTS: displays the info of the candidate
    public void viewCandidatesInfo() {
        boolean keepGoing = true;

        while (keepGoing) {
            System.out.println("\tb -> go back to the configure candidates menu");
            System.out.println("\tEnter the number of the candidate you would like to view the info for");
            System.out.println("\t" + currElection.getListCandidateNames());
            String userInput = input.nextLine();
            Candidate candidateIndex = currElection.getCandidateByIndex(userInput);

            if (userInput.equals("b")) {
                keepGoing = false;
            } else if (candidateIndex == null) {
                System.out.println("You have selected an incorrect candidate number");
            } else {
                System.out.println(candidateIndex.getCandidateInfo());
                keepGoing = false;
            }
        }
    }
}
