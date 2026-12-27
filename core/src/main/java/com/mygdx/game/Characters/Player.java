package com.mygdx.game.Characters;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Player {
    private Texture texture;
    private float x, y;
    private float width, height; // уменьшенные размеры картинки
    private float moveSpeed = 300f;

    public Player(Texture texture, float startX, float startY) {
        this.texture = texture;

        // 👇 МЕНЯЙ ЭТО ЧИСЛО, ЧТОБЫ СДЕЛАТЬ ПЕРСОНАЖА БОЛЬШЕ ИЛИ МЕНЬШЕ
        float targetWidth = 120f;

        this.width = targetWidth;
        // Высоту считаем пропорционально, чтобы картинка не растягивалась
        this.height = texture.getHeight() * (targetWidth / texture.getWidth());

        this.x = startX - width / 2f;
        this.y = startY;
    }

    public void update() {
        if (x < 0) {
            x = 0;
        }
        if (x + width > Gdx.graphics.getWidth()) {
            x = Gdx.graphics.getWidth() - width;
        }
    }

    public void render(SpriteBatch batch) {
        // Рисуем картинку с новыми уменьшенными width и height
        batch.draw(texture, x, y, width, height);
    }

    public void run(int direction) {
        x += direction * moveSpeed * Gdx.graphics.getDeltaTime();
    }

    public void dispose() {
        texture.dispose();
    }
}
