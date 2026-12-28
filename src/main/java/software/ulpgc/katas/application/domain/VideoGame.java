package software.ulpgc.katas.application.domain;

public record VideoGame(String title, String platform, int year, int score) {
    public VideoGame {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("el título está vacío");
        }
        if (platform == null || platform.isBlank()) {
            throw new IllegalArgumentException("la plataforma está vacía");
        }
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("la puntuación debe estar entre 0 y 100: " + score);
        }
    }
}