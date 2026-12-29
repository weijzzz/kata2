package software.ulpgc.katas;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Map;

public class SummaryWriter {
    public void write(Map<String, Double> averages, OutputStream output) throws IOException {
        for (String platform : averages.keySet()) {
            String line = String.format(Locale.US, "%s: %.1f\n", platform, averages.get(platform));
            output.write(line.getBytes(StandardCharsets.UTF_8));
        }
    }
}