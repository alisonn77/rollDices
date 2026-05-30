/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.rolldices;

/**
 *
 * @author ALISON
 */

import java.util.Random;

public class RollDices {

    public static int lanzarDado() {
        Random random = new Random();
        return random.nextInt(6) + 1;
    }

    public static void main(String[] args) {

        int vidas = 5;
        int lanzamiento = 0;

        int totalPares = 0;
        int totalImpares = 0;
        int totalDadosIguales = 0;

        int consecutivosIguales = 0;

        boolean juegoActivo = true;

        while (juegoActivo) {

            lanzamiento++;

            int dado1 = lanzarDado();
            int dado2 = lanzarDado();

            int suma = dado1 + dado2;

            System.out.println("\nL" + lanzamiento);
            System.out.println("Dado 1: " + dado1);
            System.out.println("Dado 2: " + dado2);
            System.out.println("Suma: " + suma);

            // Suma par o impar
            if (suma % 2 == 0) {
                totalPares++;
                System.out.println("La suma es PAR.");
            } else {
                totalImpares++;
                vidas--;
                System.out.println("La suma es IMPAR.");
                System.out.println("Pierde una vida.");
            }

            // Par de seises
            if (dado1 == 6 && dado2 == 6) {
                vidas++;
                System.out.println("¡Par de seises! Gana una vida.");
            }

            // Dados iguales
            if (dado1 == dado2) {
                totalDadosIguales++;
                consecutivosIguales++;

                System.out.println("Dados iguales.");
            } else {
                consecutivosIguales = 0;
            }

            System.out.println("Vidas: " + vidas);

            // YOU WIN
            if (consecutivosIguales == 3) {
                System.out.println("\n***************");
                System.out.println("   YOU WIN");
                System.out.println("***************");
                juegoActivo = false;
            }

            // GAME OVER
            if (vidas <= 0) {
                System.out.println("\n***************");
                System.out.println("  GAME OVER");
                System.out.println("***************");
                juegoActivo = false;
            }
        }

        // Informe final
        System.out.println("\n===== INFORME FINAL =====");
        System.out.println("Número total de lanzamientos: " + lanzamiento);
        System.out.println("Total de tiros con suma par: " + totalPares);
        System.out.println("Total de tiros con suma impar: " + totalImpares);
        System.out.println("Total de tiros con dados iguales: " + totalDadosIguales);
    }
}
    
