package com.cdv.lawn

import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.Batch
import com.badlogic.gdx.graphics.g2d.TextureRegion
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer
import com.badlogic.gdx.maps.tiled.tiles.StaticTiledMapTile
import com.badlogic.gdx.scenes.scene2d.Actor
import com.cdv.lawn.player.LawnMower

class GrassTile extends LawnTile implements InteractableTile {
    GrassTile() {
        super(4)
    }

    @Override
    void onCollision(TiledMapTileLayer layer, int x, int y, LawnMower player) {
        layer.setCell(x, y, null)
        player.addPoints(1)
        var rand = new Random()
        LawnMower.mowingSounds[rand.nextInt(0, LawnMower.mowingSounds.length - 1)].play(Math.random() as float)
    }
}
