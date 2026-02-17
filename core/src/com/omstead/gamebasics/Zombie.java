

package com.omstead.gamebasics;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.utils.Array;

import java.util.Random;

public class Zombie {
    private Array<Sprite> zombies;
    private int damage;
    private int health;
    private float x;
    private float y;
    public Zombie(int health, int damage) {
        this.health = health;
        this.damage = damage;

        zombies = new Array<>();
        Texture zombieTexture = new Texture("zombie.png");

        // Create 10 zombie sprites and add them to the array
        for (int i = 0; i < 10; i++) {
            Sprite zombieSprite = new Sprite(zombieTexture);
            zombieSprite.setSize(80, 100);
            zombies.add(zombieSprite);
        }

        // Set the position of each zombie off screen to the right
        Random rand = new Random();
        float X = rand.nextInt(Gdx.graphics.getWidth() + 1) + Gdx.graphics.getWidth();
        float Y = rand.nextInt(Gdx.graphics.getHeight() + 1);

        
        for (Sprite zombie : zombies) {//goes through each zombie and sets a posititon
            zombie.setPosition(X, Y);
        }

       
    }

    // Getter for the zombie sprites
    public Array<Sprite> getZombies() {
        return zombies;
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }


    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

   
    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void updatePosition() { //setting the position on the x so it comes from the right
        for (Sprite zombie : zombies) {
            zombie.translateX(-1); //speed and direction
        }
    }
}
