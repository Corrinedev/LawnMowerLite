package com.cdv.lawn

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer
import com.badlogic.gdx.math.Vector2
import com.cdv.lawn.player.LawnMower

class RockTile extends LawnTile implements InteractableTile {
    RockTile() {
        super(3)
    }

    @Override
    void onCollision(TiledMapTileLayer layer, int x, int y, LawnMower player) {
        Vector2 direction = new Vector2(player.acceleration > 0f ? -10 : 10f, 0f)
        player.acceleration = player.acceleration > 0f ? -1 : 1f
        direction.rotateDeg(player.rotation)
        direction.scl(20f * Gdx.graphics.deltaTime as float)
        player.dPos.set(direction)

        if (System.currentTimeMillis() - player.invMS >= 600) {
            player.damage(1)
        }

        player.invMS = System.currentTimeMillis()
    }
}
