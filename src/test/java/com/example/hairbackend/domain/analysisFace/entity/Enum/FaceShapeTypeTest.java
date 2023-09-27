package com.example.hairbackend.domain.analysisFace.entity.Enum;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FaceShapeTypeTest {
    @Test
    public void testFind() {
        JawShapeType jawShape = JawShapeType.OVAL;
        Boolean cheekbone = false;

        FaceShapeType result = FaceShapeType.find(jawShape, cheekbone);

        assertEquals(FaceShapeType.OVAL, result);
    }
}