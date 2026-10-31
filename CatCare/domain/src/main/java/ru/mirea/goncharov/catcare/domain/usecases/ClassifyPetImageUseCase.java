package ru.mirea.goncharov.catcare.domain.usecases;

import ru.mirea.goncharov.catcare.domain.models.ClassificationResult;
import ru.mirea.goncharov.catcare.domain.repository.ClassifierRepository;

public class ClassifyPetImageUseCase {
    private final ClassifierRepository classifierRepository;

    public ClassifyPetImageUseCase(ClassifierRepository classifierRepository) {
        this.classifierRepository = classifierRepository;
    }

    public ClassificationResult execute(byte[] imageBytes) {
        if (imageBytes == null || imageBytes.length == 0) {
            return new ClassificationResult("Неизвестно", 0.0f, "Изображение не предоставлено");
        }
        return classifierRepository.classifyImage(imageBytes);
    }
}
