package com.cdv.lawn

import com.badlogic.gdx.maps.tiled.TiledMapTileLayer
import com.cdv.lawn.player.LawnMower

interface InteractableTile {
    void onCollision(TiledMapTileLayer layer, int x, int y, LawnMower player)
}
