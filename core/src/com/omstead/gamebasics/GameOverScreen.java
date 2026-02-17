package com.omstead.gamebasics;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;

public class GameOverScreen implements Screen {
	GameClass game;
	Sprite gameOver;
	
	public GameOverScreen(GameClass game) {
		// TODO Auto-generated constructor stub
		this.game = game;
	}

	@Override
	public void show() {
		Texture gameEnd = new Texture(Gdx.files.internal("gameOverScreen.jpg"));
		gameOver = new Sprite(gameEnd);
		gameOver.setPosition(0, 0);
		gameOver.setSize(640, 500);
		
	}

	@Override
	public void render(float delta) {
		Gdx.gl.glClearColor(0, 0, 1, 1);
		Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
		
		game.batch.begin();
		gameOver.draw(game.batch);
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

	@Override
	public void dispose() {
		// TODO Auto-generated method stub

	}

}

