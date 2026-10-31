package ru.mirea.goncharov.catcare.domain.models;

public class Breed {
    private final String id;
    private final String name;
    private final String temperament;
    private final String origin;
    private final String description;
    private final String lifeSpan;
    private final String imageUrl;
    private boolean isFavorite;

    public Breed(String id, String name, String temperament, String origin,
                 String description, String lifeSpan, String imageUrl, boolean isFavorite) {
        this.id = id;
        this.name = name;
        this.temperament = temperament;
        this.origin = origin;
        this.description = description;
        this.lifeSpan = lifeSpan;
        this.imageUrl = imageUrl;
        this.isFavorite = isFavorite;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getTemperament() {
        return temperament;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDescription() {
        return description;
    }

    public String getLifeSpan() {
        return lifeSpan;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }
}
