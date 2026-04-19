package com.cdv.lawn

import com.badlogic.gdx.ApplicationAdapter
import com.badlogic.gdx.Gdx
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.OrthographicCamera
import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.BitmapFont
import com.badlogic.gdx.graphics.g2d.Sprite
import com.badlogic.gdx.graphics.g2d.SpriteBatch
import com.badlogic.gdx.maps.tiled.TiledMap
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer
import com.badlogic.gdx.maps.tiled.renderers.IsometricTiledMapRenderer
import com.badlogic.gdx.scenes.scene2d.Stage
import com.badlogic.gdx.scenes.scene2d.ui.Button
import com.badlogic.gdx.scenes.scene2d.ui.Label
import com.badlogic.gdx.scenes.scene2d.ui.Skin
import com.badlogic.gdx.scenes.scene2d.ui.TextArea
import com.badlogic.gdx.scenes.scene2d.ui.TextButton
import com.badlogic.gdx.scenes.scene2d.ui.TextField
import com.badlogic.gdx.scenes.scene2d.ui.TextTooltip
import com.badlogic.gdx.scenes.scene2d.utils.BaseDrawable
import com.badlogic.gdx.scenes.scene2d.utils.SpriteDrawable
import com.badlogic.gdx.utils.ScreenUtils
import com.badlogic.gdx.utils.viewport.FitViewport
import com.badlogic.gdx.utils.viewport.ScreenViewport
import com.badlogic.gdx.utils.viewport.Viewport
import com.cdv.lawn.player.LawnMower

class Boot extends ApplicationAdapter {
    static Boot INSTANCE
    static SpriteBatch batch
    static LawnMower player
    static Stage stage
    static Viewport viewport
    static OrthographicCamera camera
    static TiledMap background
    static IsometricTiledMapRenderer backgroundRenderer
    static GUI gui
    static BitmapFont font
    static boolean gameOver = false
    static Texture gameOverTex
    long regrowTime = 0L
    static random = new Random()

    @Override
    void create() {
        INSTANCE = this
        batch = new SpriteBatch()
        font = new BitmapFont()
        gameOverTex = new Texture("game_over.png")
        camera = new OrthographicCamera()
        viewport = new FitViewport(1280, 720, camera)
        stage = new Stage(viewport, batch)
        gui = new GUI()
        gui.setFillParent(true)
        stage.addActor(gui)
        background = MapLoader.loadBackground()
        backgroundRenderer = new IsometricTiledMapRenderer(background, 1f)

        player = new LawnMower()
        LawnMower.mowerSound.looping = true
        LawnMower.mowerSound.play()
        stage.addActor(player)
        Gdx.input.setInputProcessor(stage)

        centerCamera()
    }

    void centerCamera() {
        TiledMapTileLayer layer = background.getLayers()[0] as TiledMapTileLayer
        float scale    = 1f
        float tileW    = layer.tileWidth  * scale
        float tileH    = layer.tileHeight * scale
        int   cols     = layer.width
        int   rows     = layer.height
        float centerX  = (cols * tileW) / 2f
        float centerY  = ((rows + cols) * tileH / 4f) / 4f

        camera.position.set(centerX, centerY, 0f)
        camera.update()
    }

    @Override
    void render() {
        if (!gameOver) {
            input()
            logic(Gdx.graphics.deltaTime)
            draw()
        } else {
            ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f)

            batch.begin()

            batch.draw(gameOverTex, 200, -320, 720, 720)

            batch.end()
        }
    }

    void logic(float delta) {
        stage.act(delta)
        if(System.currentTimeMillis() - regrowTime >= 200) {
            regrowTime = System.currentTimeMillis()
            var layer2 = background.getLayers()[1] as TiledMapTileLayer
            int x = random.nextInt(0, layer2.getWidth() - 1)
            int y = random.nextInt(0, layer2.getHeight() - 1)
            if(layer2.getCell(x, y) == null)
                layer2.setCell(x, y, new TiledMapTileLayer.Cell().setTile(new GrassTile()))
        }
    }

    void input() { }

    void draw() {
        ScreenUtils.clear(0.15f, 0.15f, 0.2f, 1f)
        batch.begin()
        font.draw(batch, "Points: ${player.points}", 0, 720 / 2)
        font.draw(batch, "Health: ${player.health}", 0, 720 / 2.1)
        font.draw(batch, "Fuel: ${player.fuel}", 0, 720 / 2.2)
        batch.end()

        viewport.apply()
        camera.update()

        backgroundRenderer.setView(camera)
        backgroundRenderer.render()

        stage.draw()

        gui.render()

    }

    @Override
    void resize(int width, int height) {
        viewport.update(width, height, true)
        centerCamera()
    }

    @Override
    void dispose() {
        batch.dispose()
        background.dispose()
        backgroundRenderer.dispose()
    }

    void endGame() {
        gameOver = true
    }
}
