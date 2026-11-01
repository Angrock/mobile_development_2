package ru.mirea.goncharov.listviewapp;

public class Book {
    private final String title;
    private final String author;
    private final int year;
    private final String genre;

    public Book(String title, String author, int year, String genre) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public String getGenre() {
        return genre;
    }

    @Override
    public String toString() {
        return title + " — " + author;
    }
}
