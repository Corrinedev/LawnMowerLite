package com.cdv.lawn

import com.badlogic.gdx.graphics.Texture
import com.badlogic.gdx.graphics.g2d.TextureRegion
import com.badlogic.gdx.scenes.scene2d.InputEvent
import com.badlogic.gdx.scenes.scene2d.ui.Button
import com.badlogic.gdx.scenes.scene2d.ui.Table
import com.badlogic.gdx.scenes.scene2d.ui.TextButton
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable

class GUI extends Table {
    public static texture = new TextureRegion(new Texture("gui.png")).split(64, 32)
    Button shopButton = new Button(new TextureRegionDrawable(texture[0][0]), new TextureRegionDrawable(texture[0][1]))
    boolean shopOpen = false
    Set<TextButton> ITEMS = new HashSet<>()

    GUI () {
        shopButton.addListener new ClickListener() {
            void clicked(InputEvent event, float x, float y) {
                System.out.println("shop open")
                shopOpen = !shopOpen
                ITEMS.forEach { it.setVisible(!it.visible)}
            }
        }
        this.add(shopButton)
        Shop.ITEMS.forEach (name, item)-> {
            ITEMS.add(new ItemButton(name, item.points(), item))
        }
        this.stack(ITEMS.toArray(ItemButton[]::new))
    }

    void render() {

    }
}
