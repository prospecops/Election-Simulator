package ui;

import model.Candidate;
import model.Constituency;
import model.Election;
import model.PoliticalParty;

import java.util.Scanner;

// represents a candidate menu that has an election and input from the user
public class CandidateMenu {
    private Election currElection;
    private Scanner input;

    /*
     * EFFECTS: creates a candidate menu
     */
    public CandidateMenu(Election currElection, Scanner input) {
        this.currElection = currElection;
        this.input = input;
    }

    /*
    * EFFECTS: displays the "Configure Candidates Menu" options and processes user input
    */
    public void displayConfigureCandidatesMenu() {
        boolean keepGoing = true;

        
        while (keepGoing) {
            System.out.println("\n\u001B[34m╔════════════════════════════════════════════════╗");
            System.out.println("║         \u001B[1mCONFIGURE CANDIDATES MENU\u001B[0m\u001B[34m               ║");
            System.out.println("╚════════════════════════════════════════════════╝\u001B[0m");
            System.out.println("\nPlease select from the following options:");
            System.out.println("  \u001B[33m[a]\u001B[0m -> Add a candidate");
            System.out.println("  \u001B[33m[v]\u001B[0m -> View the candidates");
            System.out.println("  \u001B[33m[i]\u001B[0m -> View the candidates info");
            System.out.println("  \u001B[33m[b]\u001B[0m -> Go back to the configure elections menu");

            String userInput = input.nextLine().toLowerCase().trim();
            if (userInput.equals("b")) {
                keepGoing = false;
            } else {
                processMenuInput(userInput);
            }
        }
    }


    /*
     * EFFECTS: processes user input and calls appropriate method prints invalid selection if needed
     */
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

    /*
     * MODIFIES: this
     * EFFECTS: guides user through adding a candidate to the current election or lets them go back
     */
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

    /*
     * EFFECTS: gets candidate name from user input or returns null if user chooses to go back
     */
    private String getCandidateName() {
        System.out.println("\nEnter the name of the candidate you would like to create for election "
                + currElection.getElectionName());
        System.out.println("  \u001B[33m[b]\u001B[0m -> Go back to the previous menu");

        String candidateName = input.nextLine().trim();

        if (candidateName.equalsIgnoreCase("b")) {
            return null;
        }
        return candidateName;
    }

    /*
     * MODIFIES: this
     * EFFECTS: creates a new candidate and adds to the current election
     */
    private void createAndAddCandidate(String candidateName, PoliticalParty selectedPoliticalParty,
                                       Constituency selectedConstituency, Integer votesReceived) {
        Candidate newCandidate = new Candidate(candidateName, selectedPoliticalParty, selectedConstituency);
        newCandidate.setTotalCandidateVR(votesReceived);
        addCandidateHelper(newCandidate, selectedPoliticalParty, selectedConstituency);
    }

    /*
     * EFFECTS: selects a political party for candidate from the menu returns selected party or null
     */
    private PoliticalParty selectPoliticalParty() {
        PoliticalPartyMenu politicalPartyMenu = new PoliticalPartyMenu(currElection, input);
        return politicalPartyMenu.selectPoliticalParty();
    }

    /*
     * EFFECTS: selects a constituency for candidate from the menu returns selected constituency or null
     */
    private Constituency selectConstituency() {
        ConstituencyMenu constituencyMenu = new ConstituencyMenu(currElection, input);
        return constituencyMenu.selectConstituency();
    }

    /*
     * EFFECTS: gets votes received for candidate returns number of votes or null if invalid
     */
    private Integer candidatesVotesReceived() {
        VotingMenu votingMenu = new VotingMenu(currElection, input);
        return votingMenu.displayVotingMenu();
    }

    /*
     * MODIFIES: this
     * EFFECTS: adds candidate to election or informs if already added or party already present
     */
    private void addCandidateHelper(Candidate newCandidate, PoliticalParty candidatePoliticalParty,
            Constituency candidateConstituency) {
        if (candidateConstituency.checkPoliticalPartyInConstituency(candidatePoliticalParty)) {
            System.out.println("Political party " + newCandidate.getCandidatePoliticalParty().getPoliticalPartyName()
                    + " already has candidate in constituency");
        } else if (currElection.checkCandidateSimilarNameExists(newCandidate)) {
            System.out.println("The candidate " + newCandidate.getCandidateName()
                    + " already exists in " + currElection.getElectionName());
        } else {
            currElection.addCandidate(newCandidate);
            System.out.println("\nYou have created candidate " + newCandidate.getCandidateName());
        }
    }

    /*
     * EFFECTS: displays list of candidates in current election
     */
    public void viewCandidates() {
        System.out.println(currElection.getListCandidateNames());
    }

    /*
     * EFFECTS: allows user to view info for a specific candidate by selecting their index
     */
    public void viewCandidatesInfo() {
        boolean keepGoing = true;

        while (keepGoing) {
            System.out.println("Enter the number of the candidate you would like to view the info for");
            System.out.println(currElection.getListCandidateNames());
            System.out.println("  \u001B[33m[b]\u001B[0m -> Go back to the previous menu");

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
