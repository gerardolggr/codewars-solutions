package com.gerardolggr.numeronarcisista;

import org.junit.Test;
import static org.junit.Assert.*;
public class NumeroNarcisistaTest {
    
    public NumeroNarcisistaTest() {
    }

    @Test
    public void numeroNarcisista() {
        NumeroNarcisista instance = new NumeroNarcisista();
        int number = 153;
        
        boolean esNarcisista = instance.numeroNarcisista(number);
        
        assertFalse(esNarcisista);
    }
    
}
