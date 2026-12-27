package com.mygdx.game.Screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.mygdx.game.Settings.Main;
import com.mygdx.game.Characters.Player;

public class ScreenGame implements Screen {
    private SpriteBatch batch;
    private Texture backgroundTexture;
    private Texture playerTexture;
    private Player player;

    Main main;
    boolean isGameOver;
    int gamePoints;

    public ScreenGame(Main main) {
        this.main = main;

        // Инициализируем отрисовщик и загружаем текстуры
        batch = new SpriteBatch();
        backgroundTexture = new Texture("background.png"); // Укажи имя файла фона
        playerTexture = new Texture("player.png");         // Укажи имя файла игрока

        player = new Player(playerTexture, Gdx.graphics.getWidth() / 2f, 50f);
    }

    @Override
    public void show() {
    }

    @Override
    public void render(float delta) {
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            player.run(-1);
        }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            player.run(1);
        }
        player.update();

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.begin();
        batch.draw(backgroundTexture, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        player.render(batch);
        batch.end();
    }


    @Override
    public void resize(int width, int height) {
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        batch.dispose();
        backgroundTexture.dispose();
        playerTexture.dispose();
        player.dispose();
    }
}
