package com.pucan4c.rotp_otw.client.render;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.awt.image.BufferedImage;
import java.io.InputStream;

import javax.imageio.ImageIO;

import org.junit.Test;

public class TimeStopIconTest {
    @Test
    public void actionIconIsCenteredHorizontally() throws Exception {
        try (InputStream stream = getClass().getClassLoader().getResourceAsStream("assets/rotp_otw/textures/action/otw_time_stop.png")) {
            assertNotNull(stream);
            BufferedImage image = ImageIO.read(stream);
            assertNotNull(image);
            assertEquals(32, image.getWidth());
            assertEquals(32, image.getHeight());
            int left = image.getWidth();
            int right = -1;
            for (int y = 0; y < image.getHeight(); y++) {
                for (int x = 0; x < image.getWidth(); x++) {
                    if ((image.getRGB(x, y) >>> 24) != 0) {
                        left = Math.min(left, x);
                        right = Math.max(right, x);
                    }
                }
            }
            assertEquals(2, left);
            assertEquals(29, right);
        }
    }
}
