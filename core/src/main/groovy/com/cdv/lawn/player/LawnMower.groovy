package com.cdv.lawn.player

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.audio.Music
import com.badlogic.gdx.audio.Sound
import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.Batch
import com.badlogic.gdx.graphics.g2d.TextureRegion
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer
import com.badlogic.gdx.math.Affine2
import com.badlogic.gdx.math.Vector2
import com.badlogic.gdx.scenes.scene2d.Actor
import com.cdv.lawn.Boot
import com.cdv.lawn.InteractableTile
import com.cdv.lawn.Mower

import static com.badlogic.gdx.Input.Keys.*

class LawnMower extends Actor {
    public static final mower = new TextureRegion(new Texture("lawnmower.png")).split(32, 32)
    public static final ecoMower = new TextureRegion(new Texture("eco_lawnmower.png")).split(32, 32)
    static final mowingSounds = new Sound[]{loadSound("grass1"), loadSound("grass2"), loadSound("grass3"), loadSound("grass4"), loadSound("grass5")}
    static final hurtSound = loadSound("metal_pipe")
    static final mowerSound = loadMusic("mower")
    static final mowerMusic = loadMusic("mower")
    Mower currentMower = new Mower(2.0f, 0.88f, 100, 0.025f, 1f, 1f, 5, 0, mower)
    float rotation = 0f
    Vector2 pos = new Vector2()
    Vector2 dPos = new Vector2()
    float acceleration = 0f
    float rotationSpeed = 1f
    float speed = 2f
    int points = 0
    int health = 5
    long invMS = 0L
    float friction = 0.88f
    int fuel = 100
    long fuelTime = 0L

    LawnMower() {
        super()
    }

    @Override
    void act(float delta) {
        interactWithTiles()
        setSize(currentMower.cuttingRadius() * 8f as float, currentMower.cuttingRadius() * 8f as float)

        if(System.currentTimeMillis() - fuelTime >= 800) {
            fuel -= 1
            fuelTime = System.currentTimeMillis()

            if(fuel <= 0) {
                Boot.INSTANCE.endGame()
            }
        }
        if(health <= 0) {
            Boot.INSTANCE.endGame()
        }
        pos.add(dPos)

        if(keyPress(SPACE)) {
            rotationSpeed = (float) (currentMower.turningSpeed() * 2)
            speed = currentMower.speed() / 2
            friction = 0.96f
        } else {
            rotationSpeed = currentMower.turningSpeed()
            speed = currentMower.speed()
            friction = currentMower.friction()
        }

        if (keyPress(W)) {
            acceleration += currentMower.acceleration()
        }
        if (keyPress(A)) {
            rotation += rotationSpeed
        }
        if (keyPress(S)) {
            acceleration -= currentMower.acceleration()
        }
        if (keyPress(D)) {
            rotation -= rotationSpeed
        }

        if(acceleration > 1f) acceleration = 1f
        if(acceleration < -1f) acceleration = -1f

        Vector2 direction = new Vector2(acceleration * speed as float, 0)
        direction.rotateDeg(rotation)
        direction.scl(5f * delta as float)
        dPos.add(direction)

        dPos.scl(friction**(delta * 60) as float)
        acceleration *= friction**(delta * 60f)
    }

    void interactWithTiles() {
        def layer = Boot.background.layers[1] as TiledMapTileLayer
        float tileWidth  = layer.getTileWidth()
        float tileHeight = layer.getTileHeight()

        // Define your AABB corners (adjust these to match your entity's actual bounds)
        float left   = pos.x - width / 2
        float right  = pos.x + width / 2
        float top    = pos.y + height / 2
        float bottom = pos.y - height / 2

        // Sample all four corners + center to cover the AABB
        float[][] points = [
            [left,    bottom],
            [right,   bottom],
            [left,    top   ],
            [right,   top   ],
            [pos.x,   pos.y ]
        ]

        Set<String> visited = new HashSet<>()

        for (float[] point : points) {
            float px = point[0]
            float py = point[1]

            float isoX = (px / (tileWidth  / 2) - py / (tileHeight / 2)) / 2
            float isoY = (py / (tileHeight / 2) + px / (tileWidth  / 2)) / 2

            int tileX = (int) Math.floor(isoX)
            int tileY = (int) Math.floor(isoY)

            // Skip tiles we've already processed
            String key = "${tileX},${tileY}"
            if (visited.contains(key)) continue
            visited.add(key)

            def cell = layer.getCell(tileX, tileY)
            if (cell != null) {
                def tile = cell.tile
                if (tile instanceof InteractableTile) {
                    tile.onCollision(layer, tileX, tileY, this)
                }
            }
        }
    }

    void draw(Batch batch, float parentAlpha) {
        var invTime = System.currentTimeMillis() - invMS
        final affine = new Affine2()
        affine.translate(pos.x as float, pos.y + 16f as float)
        if(invTime == -1 && (invMS * 100) % 10 == 0) {
            batch.setColor(255, 155, 155, 100)
        } else {
            batch.setColor(255, 255, 255, 255)
        }
        drawStackedSprites(batch, affine, rotation)
    }

    void drawStackedSprites(Batch batch, Affine2 affine, float rotation) {
        var iPos = 0
        for (r1 in currentMower.texture()) {
            for (r2 in r1) {
                iPos++
                final t = new Affine2(affine).translate(0f, iPos)
                t.rotate(rotation)
                t.translate(-16f, -16f)
                batch.draw(r2, r2.regionWidth, r2.regionHeight, t)
            }
        }
    }

    static boolean keyPress(int key) {
        return Gdx.input.isKeyPressed(key)
    }

    void addPoints(int p) {
        this.points += p
    }

    void damage(int amount) {
        this.health -= amount
        hurtSound.play()
    }

    static Sound loadSound(String name) {
        return Gdx.audio.newSound(Gdx.files.local("${name}.mp3"))
    }
    static Music loadMusic(String name) {
        return Gdx.audio.newMusic(Gdx.files.local("${name}.mp3"))
    }
}
