package ru.mirea.goncharov.picassoapp;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

public class PicassoAppTest {

    @Test
    public void testGalleryItemModel() {
        GalleryItem item = new GalleryItem("МИРЭА", "Главный кампус", "https://example.com/photo.jpg");
        assertNotNull(item);
        assertEquals("МИРЭА", item.getTitle());
        assertEquals("Главный кампус", item.getDescription());
        assertEquals("https://example.com/photo.jpg", item.getImageUrl());
    }

    @Test
    public void testCircleTransformKey() {
        CircleTransform transform = new CircleTransform();
        assertEquals("circle", transform.key());
    }
}
