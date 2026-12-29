package com.diogo.gameof24;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        String playerName; //Stores the player's name

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the game of 24!");
        System.out.println();

        System.out.println("What is your name?");
        System.out.print("> ");

        playerName = scanner.nextLine();

        System.out.println();

        System.out.println("Hello, " + playerName + "!");

        System.out.println();

        String gameMenu = """
                ===================================
                           Game of 24
                ===================================
                
                1. Start New Game
                2. How To Play
                0. Exit
                """;



        System.out.println(gameMenu);

        System.out.println();

        int option;

        System.out.println("Choose an option:");
        System.out.print("> ");
        option = scanner.nextInt();


        switch (option) {
            case 1 -> {
                System.out.println("Starting a new game...");
                System.out.println(gameMenu);
                System.out.println("Choose an option:");
                System.out.print("> ");
                option = scanner.nextInt();
            }
            case 2 -> {
                System.out.println("The objective is to make 24 using four numbers and mathematical operators.");
                System.out.println(gameMenu);
                System.out.println("Choose an option:");
                System.out.print("> ");
                option = scanner.nextInt();
            }
            case 0 -> {
                System.out.println("Goodbye, " + playerName + "!");
                System.out.println(gameMenu);
                System.out.println("Choose an option:");
                System.out.print("> ");
                option = scanner.nextInt();
            }
            default -> System.out.println("Invalid option!");
        }
    }
}
