package com.omstead.gamebasics;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;

public class StartScreen implements Screen, InputProcessor{
	GameClass game;
	Sprite startBckgrnd;
	
	// set the GameClass so that you can use its SpriteBatch
	public StartScreen(GameClass game) {
		this.game = game;
	}
	
	// code to run at the start of the screen
	@Override
	public void show() {
		// set the InputProcessor to process input in this class
		Gdx.input.setInputProcessor(this);
		
		// display the start screen image
		Texture start = new Texture(Gdx.files.internal("StartScreen .png"));
		startBckgrnd = new Sprite(start);
		startBckgrnd.setPosition(0,0);
		startBckgrnd.setSize(650, 500);
	}

	@Override
	// called over and over again
	public void render(float delta) {
		// clear the screen
		Gdx.gl.glClearColor(0, 0, 1, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		
		// draw sprites on screen
		game.batch.begin();
		startBckgrnd.draw(game.batch);
		game.batch.end();
	}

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

	// on screen end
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
	// input processing - touch down event
	public boolean touchDown(int screenX, int screenY, int pointer, int button) {
		// transition to GameScreen
		game.setScreen(new GameScreen(game));
		return true;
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

	public boolean scrolled(int amount) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean touchCancelled(int screenX, int screenY, int pointer, int button) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean scrolled(float amountX, float amountY) {
		// TODO Auto-generated method stub
		return false;
	}

}

