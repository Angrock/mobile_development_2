package ru.mirea.goncharov.catcare.data.models;

public class BreedDataModel {
    private final String id;
    private final String name;
    private final String temperament;
    private final String origin;
    private final String description;
    private final String lifeSpan;
    private final String imageUrl;

    public BreedDataModel(String id, String name, String temperament, String origin,
                          String description, String lifeSpan, String imageUrl) {
        this.id = id;
        this.name = name;
        this.temperament = temperament;
        this.origin = origin;
        this.description = description;
        this.lifeSpan = lifeSpan;
        this.imageUrl = imageUrl;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getTemperament() { return temperament; }
    public String getOrigin() { return origin; }
    public String getDescription() { return description; }
    public String getLifeSpan() { return lifeSpan; }
    public String getImageUrl() { return imageUrl; }
}
