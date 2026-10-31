package ru.mirea.goncharov.catcare.domain.models;

public class ClassificationResult {
    private final String label;
    private final float confidence;
    private final String breedDescription;

    public ClassificationResult(String label, float confidence, String breedDescription) {
        this.label = label;
        this.confidence = confidence;
        this.breedDescription = breedDescription;
    }

    public String getLabel() {
        return label;
    }

    public float getConfidence() {
        return confidence;
    }

    public String getBreedDescription() {
        return breedDescription;
    }

    public String getFormattedConfidence() {
        return String.format(java.util.Locale.US, "%.1f%%", confidence * 100);
    }
}
