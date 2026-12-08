package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RectangleTest {

    @Test
    public void testGetArea() {
        Rectangle rect = new Rectangle(5.0, 10.0);
        // ตรวจสอบว่าพื้นที่เท่ากับ 50.0 (กำหนดค่าคลาดเคลื่อนทศนิยม 0.0001)
        assertEquals(50.0, rect.getArea(), 0.0001);
    }

    @Test
    public void testSettersAndArea() {
        Rectangle rect = new Rectangle(2.0, 3.0);
        rect.setWidth(7.5);
        rect.setHeight(4.0);

        assertEquals(7.5, rect.getWidth(), 0.0001);
        assertEquals(4.0, rect.getHeight(), 0.0001);
        assertEquals(30.0, rect.getArea(), 0.0001);
    }

    @Test
    void testCalculateAreaWithZeroWidth() {
        Rectangle rectangle = new Rectangle(0, 5);
        assertEquals(0.0, rectangle.getArea(), 0.0001);
    }

    @Test
    void testCalculateAreaWithZeroHeight() {
        Rectangle rectangle = new Rectangle(5, 0);
        assertEquals(0.0, rectangle.getArea(), 0.0001);
    }

    @Test
    void testNegativeWidthThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Rectangle(-5, 3));
    }

    @Test
    void testNegativeHeightThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new Rectangle(5, -3));
    }

    @Test
    void testNegativeWidthSetterThrowsException() {
        Rectangle rectangle = new Rectangle(5, 3);
        assertThrows(IllegalArgumentException.class,
                () -> rectangle.setWidth(-1));
    }

    @Test
    void testNegativeHeightSetterThrowsException() {
        Rectangle rectangle = new Rectangle(5, 3);
        assertThrows(IllegalArgumentException.class,
                () -> rectangle.setHeight(-1));
    }
}
