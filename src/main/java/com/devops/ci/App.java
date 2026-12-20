package com.devops.ci;

public class App {
    public static void main(String[] args) {
        Calculatrice c = new Calculatrice();
        System.out.println("CI demo - 2 + 3 = " + c.additionner(2, 3));
    }
}
