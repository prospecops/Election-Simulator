package model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;



import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CandidateTest {
    private Candidate testCandidate1;
    private PoliticalParty testPoliticalParty1;
    private Constituency testConstituency1;

    @BeforeEach
    void runBefore(){
        testPoliticalParty1 = new PoliticalParty("Liberal");
        testConstituency1 = new Constituency("UBC");

        testCandidate1 = new Candidate("Paul Ratchford", tes