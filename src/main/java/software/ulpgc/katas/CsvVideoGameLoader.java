package software.ulpgc.katas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CsvVideoGameLoader implements VideoGameLoader {

    @Override
    public List<VideoGame> load(InputStream input) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8));
        List<VideoGame> games = new ArrayList<>();
        reader.readLine(); // cabecera
        String line;
        while ((line = reader.readLine()) != null) {
            games.add(parse(line));
        }
        return games;
    }

    private VideoGame parse(String line) throws IOException {
        String[] fields = line.split(";");
        if (fields.length != 4) {
            throw new IOException("fila no válida: " + line);
        }
        try {
            return new VideoGame(fields[0], fields[1], Integer.parseInt(fields[2]), Integer.parseInt(fields[3]));
        } catch (NumberFormatException e) {
            throw new IOException("fila no válida: " + line);
        }
    }
}
