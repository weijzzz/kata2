package software.ulpgc.katas.application.ports;

import software.ulpgc.katas.application.domain.LoadResult;

import java.io.IOException;
import java.io.InputStream;

public interface VideoGameLoader {
    LoadResult load(InputStream input) throws IOException;
}