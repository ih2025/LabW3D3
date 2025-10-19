package com.ironhack.labc;

import java.util.ArrayList;

public class Exercise3 {
    public static void main(String[] args) {
        ArrayList<String> guests = new ArrayList<>();

        // Inicialmete 5 invitados
        guests.add("Einstein");     // 0
        guests.add("Newton");       // 1
        guests.add("Curie");   // 2
        guests.add("Tesla");
        guests.add("Hawking");

        System.out.println("Initial guest list: " + guests);

        // 2º y el 3º se dan de baja
        guests.remove(1);
        guests.remove(2);
        System.out.println("After removals: " + guests);

        // Entra en el puesto 2 el personaje X
        guests.add(1, "personaX");
        System.out.println("After adding personX at position 2: " + guests);

        // último se pone enfermo y recomienda PersonY
        int lastIndex = guests.size() -1;
        guests.set(lastIndex, "PersonY");
        System.out.println("After replacing last with PersonY: " + guests);

        // Entra Person Z en el puesto 3
        guests.add(2, "PersonZ");
        System.out.println("Final guest list: " + guests);
    }
}
