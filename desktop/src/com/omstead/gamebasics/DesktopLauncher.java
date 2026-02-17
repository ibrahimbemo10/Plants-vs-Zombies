package com.omstead.gamebasics;


import org.lwjgl.glfw.GLFW;
import org.lwjgl.system.Configuration;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.omstead.gamebasics.*;

public class DesktopLauncher {
	static {
        // Disable the GLFW thread check
        Configuration.GLFW_CHECK_THREAD0.set(false);
    }
    public static void main(String[] arg) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setForegroundFPS(60);
        config.setTitle("libGDXbasics");

        
        
        // Create an instance of GameScreen and pass it to the Lwjgl3Application constructor
        new Lwjgl3Application(new com.omstead.gamebasics.GameClass(), config);
    }
}
