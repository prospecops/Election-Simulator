package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PoliticalPartyTest {
    private PoliticalParty testPoliticalParty;

    @BeforeEach
    void runBefore(){
        testPoliticalParty = new PoliticalParty("Conservative");
    }

    @Test
    void testConstructor(){
        assertEquals(testPoliticalParty.getPoliticalPartyName(), "Conservative");
    }

}
