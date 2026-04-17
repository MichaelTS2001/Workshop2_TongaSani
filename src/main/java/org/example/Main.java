package org.example;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Book[] books = new Book[] {
                new Book(1, "978-0-14-044913-6", "The Odyssey", false, ""),
                new Book(2, "978-0-307-27767-1", "The Road", false, ""),
                new Book(3, "978-0-7432-7356-5", "The Great Gatsby", false, ""),
                new Book(4, "978-0-06-112008-4", "To Kill a Mockingbird", false, ""),
                new Book(5, "978-0-451-52493-5", "1984", false, ""),
                new Book(6, "978-0-14-143960-0", "Pride and Prejudice", false, ""),
                new Book(7, "978-0-316-76948-8", "The Catcher in the Rye", false, ""),
                new Book(8, "978-0-547-92822-7", "The Hobbit", false, ""),
                new Book(9, "978-0-553-38679-0", "A Game of Thrones", false, ""),
                new Book(10, "978-0-14-028333-4", "Lord of the Flies", false, ""),
                new Book(11, "978-0-374-53355-7", "Sapiens: A Brief History of Humankind", false, ""),
                new Book(12, "978-0-307-38789-9", "The Girl with the Dragon Tattoo", false, ""),
                new Book(13, "978-0-385-47257-9", "Zen and the Art of Motorcycle Maintenance", false, ""),
                new Book(14, "978-0-14-044926-6", "The Iliad", false, ""),
                new Book(15, "978-0-06-085052-4", "Brave New World", false, ""),
                new Book(16, "978-1-5011-2803-5", "Thinking, Fast and Slow", false, ""),
                new Book(17, "978-1-5011-2804-2", "It", false, ""),
                new Book(18, "978-0-06-231611-0", "The Alchemist", false, ""),
                new Book(19, "978-0-8129-8160-5", "Gone Girl", false, ""),
                new Book(20, "978-1-59463-366-9", "The Kite Runner", false, "")
        };
    }
}