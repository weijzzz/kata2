package software.ulpgc.katas.application.domain;

import java.util.List;

public record LoadResult(List<VideoGame> games, List<String> errors) {
    public LoadResult {
        games = List.copyOf(games);
        errors = List.copyOf(errors);
    }
}