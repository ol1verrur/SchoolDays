package com.mygdx.game.Settings;

import com.mygdx.game.Screens.ScreenGame;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.mygdx.game.Screens.ScreenMenu;

public class Main extends Game {
    private SpriteBatch batch;
    public OrthographicCamera camera;
    public ScreenGame screenGame;
    public ScreenMenu screenMenu;

    public static final int SCR_WIDTH = 1280;
    public static final int SCR_HEIGHT = 720;

    @Override
    public void create() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCR_WIDTH, SCR_HEIGHT);

        screenGame = new ScreenGame(this);
        screenMenu = new ScreenMenu(this);
        setScreen(screenMenu);
    }



    @Override
    public void dispose() {
        batch.dispose();
    }
}
