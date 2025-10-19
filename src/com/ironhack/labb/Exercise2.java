package com.ironhack.labb;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class Exercise2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> elements = new ArrayList<>();

        String input;

        System.out.println("Enter typical elements of Sant Jordi (type 'salir to exit)");

        while(true) {
            input = scanner.nextLine();

            if (input.equalsIgnoreCase("salir")) {
                break;
            }

            elements.add(input);
        }

        System.out.println("you enteres the following elements of Sant Jordi: ");
        for (String element : elements){
            System.out.println(" - " + element);
        }
    }
}
