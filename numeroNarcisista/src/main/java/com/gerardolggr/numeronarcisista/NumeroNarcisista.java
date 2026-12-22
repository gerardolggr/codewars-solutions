/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.gerardolggr.numeronarcisista;

import java.util.List;

/**
 *
 * @author Luis
 */
public class NumeroNarcisista {

    public static void main(String[] args) {
        
    }
    
    public boolean numeroNarcisista(int number){
        List<Integer> digitosSeparados = String.valueOf(number)
            .chars()
            .mapToObj(Character::getNumericValue)
            .toList();

        long exponente = digitosSeparados.stream()          
          .count();

        int sumaNumeros = 0;
        for (int numero : digitosSeparados) {
            double numeroElevado = Math.pow(numero, exponente);
            sumaNumeros += numeroElevado;
        }

        return (sumaNumeros == number);
    }
 }
