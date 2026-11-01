package ru.mirea.goncharov.recyclerviewapp;

public class HistoricalEvent {
    private final String id;
    private final String title;
    private final String year;
    private final String description;
    private final String era;

    public HistoricalEvent(String id, String title, String year, String description, String era) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.description = description;
        this.era = era;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getYear() {
        return year;
    }

    public String getDescription() {
        return description;
    }

    public String getEra() {
        return era;
    }
}
