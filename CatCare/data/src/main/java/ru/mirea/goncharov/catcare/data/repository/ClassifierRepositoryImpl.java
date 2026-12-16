package ru.mirea.goncharov.catcare.data.repository;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import org.tensorflow.lite.Interpreter;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import ru.mirea.goncharov.catcare.domain.models.ClassificationResult;
import ru.mirea.goncharov.catcare.domain.repository.ClassifierRepository;

public class ClassifierRepositoryImpl implements ClassifierRepository {

    private static final String MODEL_FILE = "cat_breed_model.tflite";
    private static final String LABELS_FILE = "labels.txt";
    private static final int INPUT_SIZE = 224;
    private static final int CHANNELS = 3;

    private final Interpreter interpreter;
    private final List<String> labels;
    private final String initError;

    public ClassifierRepositoryImpl(Context context) {
        Interpreter tflite = null;
        List<String> loadedLabels = new ArrayList<>();
        String error = null;

        try {
            MappedByteBuffer modelBuffer = loadModelFile(context.getApplicationContext());
            Interpreter.Options options = new Interpreter.Options();
            options.setNumThreads(2);
            tflite = new Interpreter(modelBuffer, options);
            loadedLabels = loadLabels(context.getApplicationContext());
        } catch (IOException | RuntimeException e) {
            error = e.getMessage();
        }

        this.interpreter = tflite;
        this.labels = loadedLabels;
        this.initError = error;
    }

    private MappedByteBuffer loadModelFile(Context context) throws IOException {
        try (AssetFileDescriptor fileDescriptor = context.getAssets().openFd(MODEL_FILE);
             FileInputStream inputStream = new FileInputStream(fileDescriptor.getFileDescriptor())) {
            FileChannel fileChannel = inputStream.getChannel();
            long startOffset = fileDescriptor.getStartOffset();
            long declaredLength = fileDescriptor.getDeclaredLength();
            return fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength);
        }
    }

    private List<String> loadLabels(Context context) throws IOException {
        List<String> result = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(context.getAssets().open(LABELS_FILE)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                result.add(line.trim());
            }
        }
        return result;
    }

    @Override
    public ClassificationResult classifyImage(byte[] imageBytes) {
        if (interpreter == null || labels.isEmpty()) {
            return new ClassificationResult(
                    "Модель не загружена",
                    0.0f,
                    "Ошибка инициализации TensorFlow Lite: " + (initError != null ? initError : "неизвестно")
            );
        }

        Bitmap original = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
        if (original == null) {
            return new ClassificationResult(
                    "Ошибка изображения",
                    0.0f,
                    "Не удалось декодировать выбранное изображение."
            );
        }

        Bitmap scaled = Bitmap.createScaledBitmap(original, INPUT_SIZE, INPUT_SIZE, true);
        ByteBuffer inputBuffer = convertBitmapToByteBuffer(scaled);

        float[][] output = new float[1][labels.size()];
        interpreter.run(inputBuffer, output);

        int[] topIndices = getTopKIndices(output[0], 3);
        int bestIdx = topIndices[0];
        float bestConfidence = Math.max(0f, Math.min(1f, output[0][bestIdx]));
        String rawLabel = labels.get(bestIdx);
        String displayLabel = localizeLabel(rawLabel);

        StringBuilder topSummary = new StringBuilder();
        topSummary.append("Модель распознавания пород кошек (TensorFlow Lite, 67 пород) выполнила инференс.\nТоп-3 вероятности:");
        for (int idx : topIndices) {
            float conf = Math.max(0f, Math.min(1f, output[0][idx]));
            topSummary.append(String.format(
                    Locale.US,
                    "\n• %s — %.1f%%",
                    localizeLabel(labels.get(idx)),
                    conf * 100f
            ));
        }

        if (scaled != original) {
            scaled.recycle();
        }
        original.recycle();

        return new ClassificationResult(displayLabel, bestConfidence, topSummary.toString());
    }

    private ByteBuffer convertBitmapToByteBuffer(Bitmap bitmap) {
        ByteBuffer buffer = ByteBuffer.allocateDirect(INPUT_SIZE * INPUT_SIZE * CHANNELS * Float.BYTES);
        buffer.order(ByteOrder.nativeOrder());

        int[] pixels = new int[INPUT_SIZE * INPUT_SIZE];
        bitmap.getPixels(pixels, 0, INPUT_SIZE, 0, 0, INPUT_SIZE, INPUT_SIZE);

        for (int pixel : pixels) {
            buffer.putFloat(((pixel >> 16) & 0xFF) / 255.0f); // R
            buffer.putFloat(((pixel >> 8) & 0xFF) / 255.0f);  // G
            buffer.putFloat((pixel & 0xFF) / 255.0f);         // B
        }
        buffer.rewind();
        return buffer;
    }

    private int[] getTopKIndices(float[] probabilities, int k) {
        int count = Math.min(k, probabilities.length);
        int[] top = new int[count];
        boolean[] used = new boolean[probabilities.length];

        for (int i = 0; i < count; i++) {
            int maxIdx = 0;
            float maxVal = -Float.MAX_VALUE;
            for (int j = 0; j < probabilities.length; j++) {
                if (!used[j] && probabilities[j] > maxVal) {
                    maxVal = probabilities[j];
                    maxIdx = j;
                }
            }
            used[maxIdx] = true;
            top[i] = maxIdx;
        }
        return top;
    }

    private String localizeLabel(String label) {
        switch (label.toLowerCase(Locale.US)) {
            case "abyssinian":
                return "Абиссинская (Abyssinian)";
            case "bengal":
                return "Бенгальская (Bengal)";
            case "birman":
                return "Бирманская (Birman)";
            case "bombay":
                return "Бомбейская (Bombay)";
            case "british shorthair":
                return "Британская короткошёрстная (British Shorthair)";
            case "burmese":
                return "Бурманская (Burmese)";
            case "domestic short hair":
                return "Домашняя короткошёрстная (Domestic Short Hair)";
            case "domestic medium hair":
                return "Домашняя полудлинношёрстная (Domestic Medium Hair)";
            case "domestic long hair":
                return "Домашняя длинношёрстная (Domestic Long Hair)";
            case "egyptian mau":
                return "Египетская мау (Egyptian Mau)";
            case "exotic shorthair":
                return "Экзотическая короткошёрстная (Exotic Shorthair)";
            case "himalayan":
                return "Гималайская (Himalayan)";
            case "maine coon":
                return "Мейн-кун (Maine Coon)";
            case "munchkin":
                return "Манчкин (Munchkin)";
            case "norwegian forest":
                return "Норвежская лесная (Norwegian Forest)";
            case "persian":
                return "Персидская (Persian)";
            case "ragdoll":
                return "Рэгдолл (Ragdoll)";
            case "russian blue":
                return "Русская голубая (Russian Blue)";
            case "scottish fold":
                return "Шотландская вислоухая (Scottish Fold)";
            case "siamese":
            case "applehead siamese":
                return "Сиамская (" + label + ")";
            case "siberian":
                return "Сибирская (Siberian)";
            case "sphynx - hairless":
                return "Сфинкс (Sphynx)";
            case "tabby":
                return "Табби / Полосатая (Tabby)";
            case "tiger":
                return "Тигровый окрас (Tiger)";
            case "turkish angora":
                return "Турецкая ангора (Turkish Angora)";
            case "turkish van":
                return "Турецкий ван (Turkish Van)";
            default:
                return label;
        }
    }
}
