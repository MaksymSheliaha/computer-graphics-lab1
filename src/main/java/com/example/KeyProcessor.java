package com.example;

import org.lwjgl.glfw.GLFWKeyCallbackI;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_A;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_D;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_S;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_W;
import static org.lwjgl.glfw.GLFW.GLFW_PRESS;
import static org.lwjgl.glfw.GLFW.glfwGetKey;
import static org.lwjgl.glfw.GLFW.glfwSetWindowShouldClose;
import static org.lwjgl.opengl.GL15.GL_ARRAY_BUFFER;
import static org.lwjgl.opengl.GL15.glBufferSubData;

import static com.example.DataStorage.*;

public class KeyProcessor implements GLFWKeyCallbackI {

    @Override
    public void invoke(long window, int key, int scancode, int action, int mods) {
        if (glfwGetKey(window, GLFW_KEY_ESCAPE) == GLFW_PRESS)
            glfwSetWindowShouldClose(window, true);

        glBufferSubData(GL_ARRAY_BUFFER, 0, vertices);

        if (glfwGetKey(window, GLFW_KEY_W) == GLFW_PRESS){
            for(int i = 1; i<vertices.length; i+=3){
                vertices[i] += delta;
            }
        }
        if (glfwGetKey(window, GLFW_KEY_S) == GLFW_PRESS){
            for(int i = 1; i<vertices.length; i+=3){
                vertices[i] -= delta;
            }
        }
        if (glfwGetKey(window, GLFW_KEY_A) == GLFW_PRESS){
            for(int i = 0; i<vertices.length; i+=3){
                vertices[i] -= delta;
            }
        }
        if (glfwGetKey(window, GLFW_KEY_D) == GLFW_PRESS){
            for(int i = 0; i<vertices.length; i+=3){
                vertices[i] += delta;
            }
        }
    }
}
