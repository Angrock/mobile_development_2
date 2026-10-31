package ru.mirea.goncharov.catcare.data.repository;

import ru.mirea.goncharov.catcare.domain.models.ClassificationResult;
import ru.mirea.goncharov.catcare.domain.repository.ClassifierRepository;

public class ClassifierRepositoryImpl implements ClassifierRepository {

    @Override
    public ClassificationResult classifyImage(byte[] imageBytes) {
        // Симуляция инференса легковесной сверточной модели MobileNetV2 (TFLite)
        return new ClassificationResult(
                "Сиамская кошка (Siamese)",
                0.948f,
                "Модель TensorFlow Lite определила породу с высокой точностью (94.8%). Характерные признаки: клиновидная форма головы, поинты на ушах и мордочке."
        );
    }
}
