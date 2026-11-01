package ru.mirea.goncharov.catcare.data.storage.network;

import com.google.gson.annotations.SerializedName;

public class TheCatApiBreedDto {

    @SerializedName("id")
    private String id;

    @SerializedName("name")
    private String name;

    @SerializedName("temperament")
    private String temperament;

    @SerializedName("origin")
    private String origin;

    @SerializedName("description")
    private String description;

    @SerializedName("life_span")
    private String lifeSpan;

    @SerializedName("image")
    private TheCatApiImageDto image;

    public String getId() { return id; }
    public String getName() { return name; }
    public String getTemperament() { return temperament; }
    public String getOrigin() { return origin; }
    public String getDescription() { return description; }
    public String getLifeSpan() { return lifeSpan; }
    public TheCatApiImageDto getImage() { return image; }

    public static class TheCatApiImageDto {
        @SerializedName("url")
        private String url;

        public String getUrl() { return url; }
    }
}
