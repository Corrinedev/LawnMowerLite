package com.cdv.lawn

import com.badlogic.gdx.maps.MapLayer
import com.badlogic.gdx.maps.tiled.TiledMap
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer

class MapLoader {
    static TiledMap loadBackground() {
        var map = new TiledMap()
        var random = new Random()
        var layer = new TiledMapTileLayer(20, 20, 32, 20)
        var layer2 = new TiledMapTileLayer(20, 20, 32, 20)
        for (var x in 0..layer.width) {
            for (var y in 0..layer.height) {
                layer.setCell(x, y, new TiledMapTileLayer.Cell().setTile(new GroundTile(0)))
            }
        }
        for (var x in 0..layer2.width) {
            for (var y in 0..layer2.height) {
                if(random.nextFloat() > 0.1)
                    layer2.setCell(x, y, new TiledMapTileLayer.Cell().setTile(new GrassTile()))
                else if(random.nextFloat() > 0.2)
                    layer2.setCell(x, y, new TiledMapTileLayer.Cell().setTile(new RockTile()))
                else layer2.setCell(x, y, new TiledMapTileLayer.Cell().setTile(new FuelTile()))
            }
        }
        map.layers.add(layer)
        map.layers.add(layer2)
        return map
    }

    static TiledMap loadGrass() {
        var map = new TiledMap()
        var layer = new TiledMapTileLayer(32, 32, 32, 20)
        for (var x in 0..<layer.width) {
            for (var y in 0..<layer.height) {
                layer.setCell(x, y, new TiledMapTileLayer.Cell().setTile(new GrassTile()))
            }
        }
        map.layers.add(layer)
        return map
    }
}
