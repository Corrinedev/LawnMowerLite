package com.cdv.lawn

import com.badlogic.gdx.graphics.g2d.TextureRegion

record Mower(
    float speed = 2.0,
    float friction = 0.88,
    int fuel = 100,
    float acceleration = 0.05f,
    float turningSpeed = 1.0f,
    float cuttingRadius = 1.0f,
    int health = 5,
    int points = 0,
    TextureRegion[][] texture
) {}
