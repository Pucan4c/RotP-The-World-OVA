package com.pucan4c.rotp_otw.client.render;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import javax.imageio.ImageIO;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.Test;

public class FuelTruckResourcesTest {
    @Test
    public void truckTextureAndItemModelAreAvailable() throws Exception {
        ClassLoader loader = getClass().getClassLoader();
        try (InputStream texture = loader.getResourceAsStream("assets/rotp_otw/textures/entity/fuel_truck.png")) {
            assertNotNull(texture);
            BufferedImage image = ImageIO.read(texture);
            assertNotNull(image);
            assertEquals(256, image.getWidth());
            assertEquals(256, image.getHeight());
        }
        try (InputStream model = loader.getResourceAsStream("assets/rotp_otw/models/item/fuel_truck.json")) {
            assertNotNull(model);
            JsonObject json = new JsonParser().parse(new InputStreamReader(model, StandardCharsets.UTF_8)).getAsJsonObject();
            assertEquals("builtin/entity", json.get("parent").getAsString());
            assertEquals("rotp_otw:item/fuel_truck", json.getAsJsonObject("textures").get("particle").getAsString());
        }
        try (InputStream icon = loader.getResourceAsStream("assets/rotp_otw/textures/item/fuel_truck.png")) {
            assertNotNull(icon);
            BufferedImage image = ImageIO.read(icon);
            assertNotNull(image);
            assertEquals(32, image.getWidth());
            assertEquals(32, image.getHeight());
        }
        try (InputStream model = loader.getResourceAsStream("assets/rotp_otw/models/item/fuel_truck_inventory.json")) {
            assertNotNull(model);
            JsonObject json = new JsonParser().parse(new InputStreamReader(model, StandardCharsets.UTF_8)).getAsJsonObject();
            assertEquals("minecraft:item/generated", json.get("parent").getAsString());
            assertEquals("rotp_otw:item/fuel_truck", json.getAsJsonObject("textures").get("layer0").getAsString());
        }
    }
}
