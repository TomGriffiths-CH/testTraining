package uk.gov.ch.training;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class FractionsTest {

    @Test
    void FractionSimplify(){
        assertEquals("3/5", Fraction.SimpFraction(new Fraction(9,15)));
    }
    @Test
    void FractionZeroDemoninator(){
        assertThrows(IllegalArgumentException.class, () -> Fraction.SimpFraction(new Fraction(1,0)));
    }
    @Test
    void FractionNumMatchDen(){
        assertEquals("1",Fraction.SimpFraction(new Fraction(5,5)));
    }
    @Test
    void FractionDenIsOne(){
        assertEquals("7",Fraction.SimpFraction(new Fraction(7,1)));
    }

}
