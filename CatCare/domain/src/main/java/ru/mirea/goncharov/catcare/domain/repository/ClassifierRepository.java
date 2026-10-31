package ru.mirea.goncharov.catcare.domain.repository;

import ru.mirea.goncharov.catcare.domain.models.ClassificationResult;

public interface ClassifierRepository {
    ClassificationResult classifyImage(byte[] imageBytes);
}
