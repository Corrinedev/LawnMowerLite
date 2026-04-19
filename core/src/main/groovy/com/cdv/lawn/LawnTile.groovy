package com.cdv.lawn

import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.TextureRegion
import com.badlogic.gdx.maps.tiled.tiles.StaticTiledMapTile

class LawnTile extends StaticTiledMapTile {
    static final texture = TextureRegion.split(new Texture("MeadowSpriteSheet.png"), 32, 64)

    LawnTile(int tex) {
        super(texture[tex][0])
    }
}
