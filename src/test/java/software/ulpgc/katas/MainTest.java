package software.ulpgc.katas;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {
    private static final String HEADER = "title;platform;year;score\n";

    @Test
    void correctFile() throws IOException {
        try (InputStream input = Files.newInputStream(Path.of("data/videojuegos.csv"))) {
            assertEquals("PC: 91.0\nPlayStation 4: 93.0\nSwitch: 92.3\nXbox Series X: 89.5\n", summary(input));
        }
    }

    @Test
    void url() throws IOException {
        try (InputStream input = Path.of("data/videojuegos.csv").toUri().toURL().openStream()) {
            assertEquals("PC: 91.0\nPlayStation 4: 93.0\nSwitch: 92.3\nXbox Series X: 89.5\n", summary(input));
        }
    }

    @Test
    void missingFile() {
        assertThrows(NoSuchFileException.class, () -> Files.newInputStream(Path.of("data/no_existe.csv")));
    }

    @Test
    void emptyFile() throws IOException {
        assertEquals("", summary(memory("")));
    }

    @Test
    void invalidRow() {
        assertThrows(IOException.class, () -> summary(memory(HEADER + "Hades;PC;2020;noventa\n")));
    }

    @Test
    void reorderedRows() throws IOException {
        String hades = "Hades;PC;2020;93\n";
        String tetris = "Tetris;Game Boy;1989;90\n";
        assertEquals(summary(memory(HEADER + hades + tetris)), summary(memory(HEADER + tetris + hades)));
    }

    private String summary(InputStream input) throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        Main.process(input, output);
        return output.toString(StandardCharsets.UTF_8);
    }

    private InputStream memory(String text) {
        return new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8));
    }
}