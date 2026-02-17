package com.omstead.gamebasics;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;

import java.util.Random;

public class GameScreen implements Screen, InputProcessor {

    GameClass game;

    Sprite PvZMap;
    SpriteBatch batch;
    Sprite[] sunSprites;  
    Zombie zombies;  
    private int counter = 0;  
    public GameScreen(GameClass game) {
        Gdx.input.setInputProcessor(this);
        this.game = game;
        batch = new SpriteBatch();
        sunSprites = new Sprite[100]; 
        zombies = new Zombie(100, 10);  //this is the zombie class with health and damage
       
        Texture sunTexture = new Texture("suns.png");
        for (int i = 0; i < 100; i++) {
            sunSprites[i] = new Sprite(sunTexture);
            Random rand = new Random();
            int x = rand.nextInt(Gdx.graphics.getWidth() + 1);
            int y = rand.nextInt(Gdx.graphics.getHeight() + 20000);
            sunSprites[i].setPosition(x, y);
        }
    }

    @Override
    public void show() {
        Texture gamemap = new Texture(Gdx.files.internal("PvZMap.jpg"));
        PvZMap = new Sprite(gamemap);
        PvZMap.setPosition(0, 0);
        PvZMap.setSize(640, 500);
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0, 0, 1, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        game.batch.begin();
        PvZMap.draw(game.batch);
        game.batch.end();

        // Update and draw sun sprites
        batch.begin();
        for (int i = 0; i < sunSprites.length; i++) {
            sunSprites[i].translateY(-1);  // Move suns down
            sunSprites[i].draw(batch);//from l4A
        }
        batch.end();

        zombies.updatePosition();
        batch.begin();
        Array<Sprite> zombieSprites = zombies.getZombies();
        for (int i = 0; i < zombieSprites.size; i++) {
            Sprite zombie = zombieSprites.get(i);
            zombie.draw(batch);
        }
        batch.end();
        
    }

    // Rest of the methods (resize, pause, resume, hide, dispose) remain unchanged
    // ...

    @Override
    public void resize(int width, int height) {
        // TODO Auto-generated method stub
    }

    @Override
    public void pause() {
        // TODO Auto-generated method stub
    }

    @Override
    public void resume() {
        // TODO Auto-generated method stub 
    }

    @Override
    public void hide() {
        // TODO Auto-generated method stub
    }

    @Override
    public void dispose() {
        // TODO Auto-generated method stub
    }

    @Override
    public boolean keyDown(int keycode) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean keyUp(int keycode) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean keyTyped(char character) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
    	
        return false;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean scrolled(float amountX, float amountY) {
        // TODO Auto-generated method stub
        return false;
    }

	@Override
	public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
		// TODO Auto-generated method stub
		return false;
	}

}
    
