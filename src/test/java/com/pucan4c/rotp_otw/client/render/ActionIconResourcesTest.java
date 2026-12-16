package com.pucan4c.rotp_otw.client.render;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.awt.image.BufferedImage;
import java.io.InputStream;

import javax.imageio.ImageIO;

import org.junit.Test;

public class ActionIconResourcesTest {
    @Test
    public void blockAndKickBarrageIconsAreAvailable() throws Exception {
        for (String name : new String[] {"otw_block", "otw_kick_barrage"}) {
            try (InputStream stream = getClass().getClassLoader().getResourceAsStream(
                    "assets/rotp_otw/textures/action/" + name + ".png")) {
                assertNotNull(stream);
                BufferedImage image = ImageIO.read(stream);
                assertNotNull(image);
                assertEquals(32, image.getWidth());
                assertEquals(32, image.getHeight());
                assertTrue(image.getColorModel().hasAlpha());
            }
        }
    }
}
