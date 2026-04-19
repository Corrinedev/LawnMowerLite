package com.cdv.lawn

import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.TextureRegion
import com.cdv.lawn.player.LawnMower

class Shop {
    static HashMap<String, Mower> ITEMS = new HashMap<>()
        static {
            ITEMS.put("Eco Mower", new Mower(speed: 2f, fuel: 200, acceleration: 0.025f, health: 8, points: 80, texture: LawnMower.ecoMower))
        }
}
