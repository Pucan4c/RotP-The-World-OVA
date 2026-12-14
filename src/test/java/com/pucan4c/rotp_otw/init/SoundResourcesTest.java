package com.pucan4c.rotp_otw.init;

import static org.junit.Assert.*;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.junit.Test;

public class SoundResourcesTest {
    @Test
    public void voiceAndBarrageVariantsHaveValidDistinctFiles() throws Exception {
        String[] timeStop = {
                "diova_the_world", "diova_the_world_2", "diova_time_stop", "diova_time_stop_2",
                "diova_time_stop_3", "diova_toki_yo_tomare", "diova_tomare_toki_yo"
        };
        String[] otherVoices = {
                "diova_barrage", "diova_die_2", "diova_time_resumes", "diova_time_resumes_2",
                "diova_time_resumes_3", "diova_appear", "diova_cant_move"
        };
        ClassLoader loader = getClass().getClassLoader();
        try (InputStream input = loader.getResourceAsStream("assets/rotp_otw/sounds.json")) {
            assertNotNull(input);
            JsonObject sounds = new JsonParser().parse(new InputStreamReader(input, StandardCharsets.UTF_8)).getAsJsonObject();
            Set<String> voiceFiles = new HashSet<>();
            for (String name : timeStop) {
                assertEquals(1, sounds.getAsJsonObject(name).getAsJsonArray("sounds").size());
                assertTrue(voiceFiles.add(checkFile(loader, sounds, name, 0)));
            }
            assertEquals(7, voiceFiles.size());
            for (String name : otherVoices) {
                assertTrue(voiceFiles.add(checkFile(loader, sounds, name, 0)));
            }
            JsonArray barrage = sounds.getAsJsonObject("otw_barrage").getAsJsonArray("sounds");
            assertEquals(4, barrage.size());
            Set<String> barrageFiles = new HashSet<>();
            for (int i = 0; i < barrage.size(); i++) {
                assertTrue(barrageFiles.add(checkFile(loader, sounds, "otw_barrage", i)));
            }
            assertTrue(barrageFiles.contains("assets/rotp_otw/sounds/stand/otw_barrage.ogg"));
            assertTrue(barrageFiles.contains("assets/rotp_otw/sounds/stand/otw_barrage_2.ogg"));
            assertTrue(barrageFiles.contains(checkFile(loader, sounds, "diova_barrage", 0)));
            assertTrue(barrageFiles.contains(checkFile(loader, sounds, "diova_die_2", 0)));
        }
    }

    private static String checkFile(ClassLoader loader, JsonObject sounds, String name, int index) throws Exception {
        JsonObject event = sounds.getAsJsonObject(name);
        assertNotNull("Missing sound event " + name, event);
        String location = event.getAsJsonArray("sounds").get(index).getAsString();
        assertTrue(location.startsWith("rotp_otw:"));
        String path = "assets/rotp_otw/sounds/" + location.substring("rotp_otw:".length()) + ".ogg";
        try (InputStream sound = loader.getResourceAsStream(path)) {
            assertNotNull("Missing audio " + path, sound);
        }
        return path;
    }
}
