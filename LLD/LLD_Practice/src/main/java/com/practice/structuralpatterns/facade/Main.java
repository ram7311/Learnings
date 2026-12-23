package com.practice.structuralpatterns.facade;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FacadeMedia mediaFacade = new FacadeMedia();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Multimedia App!");
        System.out.println("Choose an action: playMusic, playVideo, viewImage");
        String action = scanner.nextLine();
        mediaFacade.performAction(action);
        scanner.close();
    }
}
