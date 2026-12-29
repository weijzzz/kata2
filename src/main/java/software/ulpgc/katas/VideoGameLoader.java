package software.ulpgc.katas;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public interface VideoGameLoader {
    List<VideoGame> load(InputStream input) throws IOException;
}