package ru.mirea.goncharov.catcare.data.storage.room;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "favorite_breeds")
public class FavoriteBreedEntity {

    @PrimaryKey
    @NonNull
    private String id;
    private String name;
    private String temperament;
    private String origin;
    private String description;
    private String lifeSpan;
    private String imageUrl;
    private long timestamp;

    public FavoriteBreedEntity(@NonNull String id, String name, String temperament,
                               String origin, String description, String lifeSpan,
                               String imageUrl, long timestamp) {
        this.id = id;
        this.name = name;
        this.temperament = temperament;
        this.origin = origin;
        this.description = description;
        this.lifeSpan = lifeSpan;
        this.imageUrl = imageUrl;
        this.timestamp = timestamp;
    }

    @NonNull
    public String getId() { return id; }
    public void setId(@NonNull String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTemperament() { return temperament; }
    public void setTemperament(String temperament) { this.temperament = temperament; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLifeSpan() { return lifeSpan; }
    public void setLifeSpan(String lifeSpan) { this.lifeSpan = lifeSpan; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}
