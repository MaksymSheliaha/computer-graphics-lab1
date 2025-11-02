package com.example;

public class DataStorage {

    public static final float[] vertices = {
            -0.2f, -0.6f, 0.0f, // 0
            0.3f, -0.6f, 0.0f, // 1
            -0.2f, -0.35f, 0.0f, // 2
            0.05f, -0.35f, 0.0f, // 3
            0.3f, -0.1f, 0.0f, // 4
            -0.2f, -0.1f, 0.0f, // 5
            -0.2f, -0.3f, 0.0f, // 6
            -0.35f, -0.1f, 0.0f, // 7
            -0.2f,  0.1f, 0.0f, // 8
            -0.2f, 0.4f, 0.0f, // 9
            -0.4f, 0.4f, 0.0f, // 10
            -0.4f, 0.6f, 0.0f, // 11
            -0.2f, 0.6f, 0.0f, // 12
            -0.05f, 0.75f, 0.0f, // 13
            0.2f, 0.75f, 0.0f, // 14
            0.05f, 0.6f, 0.0f, // 15
    };


    public static final int[] indices = {
            0, 2, 3,
            0, 1, 3,
            1, 5, 4,
            6, 7, 8,
            4, 5, 9,
            9, 10, 11,
            9, 11, 12,
            12, 13, 14,
            12, 14, 15
    };

    public static final int[] outlineIndices = {
            0, 1, 3, 0, 2, 3, 5, 4, 9, 12, 13, 14, 15, 12, 11, 10, 9, 8, 7, 6, 5, 4, 1, 5, 8
    };

    public static final float delta = 0.01f;

}
