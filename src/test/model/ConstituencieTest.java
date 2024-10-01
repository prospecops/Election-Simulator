package model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class ConstituencieTest {
    private Constituency testConstituencie;


    @BeforeEach
    void runBefore(){
        testConstituencie = new Constituency("Etobicoke Centre");
    }

    @Test
    void testConstructor(){
        assertEquals(testConstituencie.getConstituencieName(), "Etobicoke Centre");
    }
}
