package ru.mirea.goncharov.fragmentmanagerapp;

public class Country {
    private final String name;
    private final String capital;
    private final String population;
    private final String area;
    private final String currency;
    private final String flagEmoji;
    private final String description;

    public Country(String name, String capital, String population, String area, String currency, String flagEmoji, String description) {
        this.name = name;
        this.capital = capital;
        this.population = population;
        this.area = area;
        this.currency = currency;
        this.flagEmoji = flagEmoji;
        this.description = description;
    }

    public String getName() { return name; }
    public String getCapital() { return capital; }
    public String getPopulation() { return population; }
    public String getArea() { return area; }
    public String getCurrency() { return currency; }
    public String getFlagEmoji() { return flagEmoji; }
    public String getDescription() { return description; }
}
