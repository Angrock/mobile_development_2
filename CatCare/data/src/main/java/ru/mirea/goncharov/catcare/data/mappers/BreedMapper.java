package ru.mirea.goncharov.catcare.data.mappers;

import ru.mirea.goncharov.catcare.data.models.BreedDataModel;
import ru.mirea.goncharov.catcare.data.storage.room.FavoriteBreedEntity;
import ru.mirea.goncharov.catcare.domain.models.Breed;

public class BreedMapper {

    public static Breed fromDataModel(BreedDataModel dataModel, boolean isFavorite) {
        if (dataModel == null) return null;
        return new Breed(
                dataModel.getId(),
                dataModel.getName(),
                dataModel.getTemperament(),
                dataModel.getOrigin(),
                dataModel.getDescription(),
                dataModel.getLifeSpan(),
                dataModel.getImageUrl(),
                isFavorite
        );
    }

    public static FavoriteBreedEntity toEntity(Breed domainBreed) {
        if (domainBreed == null) return null;
        return new FavoriteBreedEntity(
                domainBreed.getId(),
                domainBreed.getName(),
                domainBreed.getTemperament(),
                domainBreed.getOrigin(),
                domainBreed.getDescription(),
                domainBreed.getLifeSpan(),
                domainBreed.getImageUrl(),
                System.currentTimeMillis()
        );
    }

    public static Breed fromEntity(FavoriteBreedEntity entity) {
        if (entity == null) return null;
        return new Breed(
                entity.getId(),
                entity.getName(),
                entity.getTemperament(),
                entity.getOrigin(),
                entity.getDescription(),
                entity.getLifeSpan(),
                entity.getImageUrl(),
                true
        );
    }
}
