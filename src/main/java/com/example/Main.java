/*
* File: Main.java
* Author: Melis Melinda
* Copyright: 2026, Melis Melinda
* Group: Szoft II-E
* Date: 2026-11-26
* Github: https://github.com/melismelinda/
* Licenc: MIT
*/

package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Melis Melinda, II-E, 2026-11-26");
        System.out.println("A program kiszámítja egy kör alapú kúp térfogatát.");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Sugár: ");
        String radiusStr = scanner.nextLine();
        double radius = Double.parseDouble(radiusStr);

        System.out.print("Magasság:");
        String magassagStr = scanner.nextLine();
        double magassag = Double.parseDouble(magassagStr);

        scanner.close();

        double volume = 1.0/3.0 * Math.pow(radius, 2) * 
            Math.PI * magassag;


        System.out.println("Térfogat: " + volume);
    }
}