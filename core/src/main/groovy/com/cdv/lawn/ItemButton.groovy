package com.cdv.lawn

import com.badlogic.gdx.scenes.scene2d.InputEvent
import com.badlogic.gdx.scenes.scene2d.ui.TextButton
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable

class ItemButton extends TextButton {
    final int points
    final Mower item

    ItemButton(String name, int points, Mower item) {
        super(name, new TextButtonStyle(new TextureRegionDrawable(GUI.texture[0][2]), new TextureRegionDrawable(GUI.texture[0][3]), null, Boot.font))
        this.points = points
        this.item = item

        this.addListener new ItemButtonListener()
    }

    class ItemButtonListener extends ClickListener {
        ItemButtonListener() {}

        void clicked(InputEvent event, float x, float y) {
            var mower = Boot.player
            System.out.println("bought $name for $points")

            if(mower.points >= points) {
                mower.currentMower = item
                mower.points -= points
            } else {

            }
        }
    }
}
