package com.example;

import org.lwjgl.glfw.*;
import org.lwjgl.opengl.*;

import static com.example.DataStorage.*;
import static org.lwjgl.glfw.Callbacks.*;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL33.*;

public class App {

    private final int SCR_WIDTH = 800;
    private final int SCR_HEIGHT = 800;

    private final ShaderLoader shaderLoader;

    private long window;

    private int shaderProgram;
    private int outlineProgram;

    private int VBO, VAO, EBO, outlineEBO;


    private App (ShaderLoader shaderLoader){
        this.shaderLoader = shaderLoader;
    }

    public void run() {
        init();
        loop();

        close();
    }

    private void init(){
        if (!glfwInit()) {
            throw new IllegalStateException("Failed loading GLFW");
        }

        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 3);
        glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 3);
        glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_CORE_PROFILE);


        window = glfwCreateWindow(SCR_WIDTH, SCR_HEIGHT, "Draw Rabbit", 0, 0);
        if (window == 0) {
            System.err.println("failed to open GLFW window");
            glfwTerminate();
            return;
        }

        glfwSetWindowAspectRatio(window, 1, 1);

        glfwMakeContextCurrent(window);

        glfwSetFramebufferSizeCallback(window, App::framebuffer_size_callback);
        glfwSetKeyCallback(window, new KeyProcessor());
        GL.createCapabilities();

        shaderProgram = shaderLoader.createShaderProgram();
        outlineProgram = shaderLoader.createOutlineShaderProgram();

        bindData();

    }

    private void loop(){
        while (!glfwWindowShouldClose(window)) {

            glBindBuffer(GL_ARRAY_BUFFER, VBO);


            glClearColor(1f, 1f, 0.0f, 1.0f);
            glClear(GL_COLOR_BUFFER_BIT);

            glUseProgram(shaderProgram);
            glBindVertexArray(VAO);

            glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, EBO);
            glPolygonMode(GL_FRONT_AND_BACK, GL_FILL);
            glDrawElements(GL_TRIANGLES, 3*9, GL_UNSIGNED_INT, 0);

            glUseProgram(outlineProgram);
            glPolygonMode(GL_FRONT_AND_BACK, GL_LINE);
            glLineWidth(3.0f);
            glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, outlineEBO);
            glDrawElements(GL_LINE_STRIP, outlineIndices.length, GL_UNSIGNED_INT, 0);

            glBindVertexArray(0);

            glfwSwapBuffers(window);
            glfwPollEvents();
        }
    }

    private static void framebuffer_size_callback(long window, int width, int height) {
        glViewport(0, 0, width, height);
    }


    private void bindData() {
        VAO = glGenVertexArrays();
        VBO = glGenBuffers();
        EBO = glGenBuffers();
        outlineEBO = glGenBuffers();


        glBindVertexArray(VAO);

        glBindBuffer(GL_ARRAY_BUFFER, VBO);
        glBufferData(GL_ARRAY_BUFFER, vertices, GL_STATIC_DRAW);

        glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, EBO);
        glBufferData(GL_ELEMENT_ARRAY_BUFFER, indices, GL_STATIC_DRAW);

        glBindBuffer(GL_ELEMENT_ARRAY_BUFFER, outlineEBO);
        glBufferData(GL_ELEMENT_ARRAY_BUFFER, outlineIndices, GL_STATIC_DRAW);


        glVertexAttribPointer(0, 3, GL_FLOAT, false, 3 * Float.BYTES, 0L);
        glEnableVertexAttribArray(0);

        glBindBuffer(GL_ARRAY_BUFFER, 0);

        glBindVertexArray(0);
    }

    private void close() {
        glDeleteVertexArrays(VAO);
        glDeleteBuffers(VBO);
        glDeleteProgram(shaderProgram);

        glfwFreeCallbacks(window);
        glfwDestroyWindow(window);

        glfwTerminate();
    }

    public static void main(String[] args){
        new App(new ShaderLoader()).run();
    }
}