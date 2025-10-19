package com.ironhack.laba;

import java.util.ArrayList;
import java.util.concurrent.LinkedTransferQueue;

public class Exercise1 {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();

        for (int i = 20; i <= 50; i++){
            numbers.add(i);
        }
        System.out.println("Numbers from 20 to 50: " + numbers);
    }
}
