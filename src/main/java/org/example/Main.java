package org.example;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Book[] books = new Book[] {
                new Book(1, "978-0-14-312774-1", "The Silent Horizon"),
                new Book(2, "978-0-671-02703-2", "Echoes of Tomorrow"),
                new Book(3, "978-0-307-47646-3", "Crimson Skies"),
                new Book(4, "978-1-4516-7331-9", "The Forgotten Path"),
                new Book(5, "978-0-06-231500-7", "Whispers in the Dark"),
                new Book(6, "978-0-385-54596-9", "Shadows of Eternity"),
                new Book(7, "978-0-525-56532-1", "The Last Ember"),
                new Book(8, "978-1-9821-3727-4", "Fading Stars"),
                new Book(9, "978-0-316-49901-9", "The Hidden Truth"),
                new Book(10, "978-1-5011-2803-5", "Broken Tides"),
                new Book(11, "978-0-593-35615-9", "A World Apart"),
                new Book(12, "978-1-250-30169-7", "The Midnight Library"),
                new Book(13, "978-1-5247-6316-9", "Fragments of Light"),
                new Book(14, "978-0-7352-1909-0", "The Infinite Storm"),
                new Book(15, "978-1-9848-2217-8", "The Glass Kingdom"),
                new Book(16, "978-0-593-18964-1", "Beyond the Horizon"),
                new Book(17, "978-0-06-297658-1", "The Lost Chronicle"),
                new Book(18, "978-0-316-54818-2", "Stormbreak"),
                new Book(19, "978-1-9821-5728-9", "The Final Cipher"),
                new Book(20, "978-0-593-49861-3", "Dreams of the Unknown")
        };

        //menu prompt
        System.out.println("---------- WELCOME TO THE BOOK STORE! ----------");
        System.out.println("\n1. Available Books");
        System.out.println("2. Check Out Books");
        System.out.println("3. Leave");


        if(input.nextInt() == 1){
            System.out.println("Checked in Books:");
            for(Book b : books){
                System.out.println(b.getID() + ". ISBN: " + b.getISBN() + ", Title: " + b.getTitle());
            }
            System.out.println("\nWould you like to check out a book?");
            System.out.println("\t1. Yes");
            System.out.println("\t2. No");

            input.nextLine();

            if(input.nextInt() == 1){
                System.out.println("Enter your name: ");
                input.;

            }
            else{

            }


        }
        else if(input.nextInt() == 2){

        }
        else{
            System.out.println("Thank you for visiting our Book Store!");
            System.exit(0);
        }
    }
}