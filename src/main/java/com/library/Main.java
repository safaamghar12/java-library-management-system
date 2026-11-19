package main.java.com.library;


import main.java.com.library.enums.Genre;

public class Main {
    public static void main(String[] args) {
        Genre genre = Genre.ROMAN;

        System.out.println(genre);
        System.out.println(genre.getDescription());
    }
}