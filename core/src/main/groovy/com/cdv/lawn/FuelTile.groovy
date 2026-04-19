package com.cdv.lawn

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.audio.Sound
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer
import com.badlogic.gdx.math.Vector2
import com.cdv.lawn.player.LawnMower

class FuelTile extends LawnTile implements InteractableTile {
    static Sound fuelSound = Gdx.audio.newSound(Gdx.files.local("fuel.mp3"))
    FuelTile() {
        super(6)
    }

    @Override
    void onCollision(TiledMapTileLayer layer, int x, int y, LawnMower player) {
        layer.setCell(x, y, null)
        player.fuel = (int) Math.min(player.currentMower.fuel(), Math.max(player.fuel + 25, 0))
        fuelSound.play()
    }
}
