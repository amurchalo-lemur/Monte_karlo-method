package org.example;

import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int iterations = 10000000;
        int trueth = 0;
        Random rand = new Random();
        for (int i = 0; i < iterations; i++) {
            float x = rand.nextFloat(-1, 1);
            float y = rand.nextFloat(-1, 1);
            if((x*2 + y*2) <= 1){
                trueth++;
            }
        }
        float pi = (float) trueth / (float) iterations * 4f;
        System.out.println("pi = " + pi);
    }
}