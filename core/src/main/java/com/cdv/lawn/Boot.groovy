package com.cdv.lawn

import com.badlogic.gdx.ApplicationAdapter
import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.badlogic.gdx.scenes.scene2d.Stage
import com.badlogic.gdx.utils.ScreenUtils
import com.badlogic.gdx.utils.viewport.FitViewport
import com.badlogic.gdx.utils.viewport.Viewport
import com.cdv.lawn.player.LawnMower

class Boot extends ApplicationAdapter {
    private SpriteBatch batch
    private LawnMower player
    private Stage stage
    private Viewport viewport

    @Override
    void create() {
        batch = new SpriteBatch()
        viewport = new FitViewport(640, 470)
        stage = new Stage(viewport, batch)
        player = new LawnMower()
    }

    @Override
    void render() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f)
        batch.begin()



        batch.end()
    }

    @Override
    void dispose() {
        batch.dispose()
        image.dispose()
    }
}
