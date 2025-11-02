package com.example;

import static org.lwjgl.opengl.GL11.GL_FALSE;
import static org.lwjgl.opengl.GL20.*;
import static org.lwjgl.opengl.GL20.glGetProgramInfoLog;

public class ShaderLoader {
    private final String vertexShaderSource = """
            #version 330 core
            layout (location = 0) in vec3 aPos;
            
            void main()
            {
               gl_Position = vec4(aPos, 1.0);
            }
            """;

    private final String fragmentShaderSource = """
            #version 330 core
            out vec4 FragColor;
            void main()
            {
               FragColor = vec4(0.f, 0.f, 1.f, 1.0f);
            }
            """;

    private final String outlineFragmentShaderSource = """
        #version 330 core
        out vec4 FragColor;
        void main()
        {
            FragColor = vec4(0.0f, 0.0f, 0.0f, 1.0f);
        }
        """;


    public int createShaderProgram() {
        int vertexShader = loadShader(GL_VERTEX_SHADER, vertexShaderSource);
        int fragmentShader = loadShader(GL_FRAGMENT_SHADER, fragmentShaderSource);

        return createShaderProgram(new int[]{vertexShader, fragmentShader});
    }

    public int createOutlineShaderProgram() {
        int vertexShader = loadShader(GL_VERTEX_SHADER, vertexShaderSource);
        int outlineFragmentShader = loadShader(GL_FRAGMENT_SHADER, outlineFragmentShaderSource);


        return createShaderProgram(new int[]{vertexShader, outlineFragmentShader});
    }

    private int loadShader(int type, String shaderSource) {
        int shader = glCreateShader(type);
        glShaderSource(shader, shaderSource);
        glCompileShader(shader);

        if (glGetShaderi(shader, GL_COMPILE_STATUS) == GL_FALSE) {
            System.err.println("ERROR::SHADER::" +
                    (type == GL_VERTEX_SHADER ? "VERTEX" : "FRAGMENT") +
                    "::COMPILATION_FAILED\n" + glGetShaderInfoLog(shader));
        }

        return shader;
    }

    private int createShaderProgram(int[] shaders){
        int program = glCreateProgram();

        for(int shader: shaders){
            glAttachShader(program, shader);
            glDeleteShader(shader);
        }

        glLinkProgram(program);

        if (glGetProgrami(program, GL_LINK_STATUS) == GL_FALSE) {
            System.err.println("ERROR::SHADER::PROGRAM::LINKING_FAILED\n" + glGetProgramInfoLog(program, 512));
        }

        return program;
    }
}
