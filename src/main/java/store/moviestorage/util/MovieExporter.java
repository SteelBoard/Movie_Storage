package store.moviestorage.util;

import javafx.collections.ObservableList;
import store.moviestorage.dto.MovieDto;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class MovieExporter {

    /**
     * Экспорт ObservableList<MovieDto> в TXT файл
     * @param movies список фильмов
     * @param filePath путь к файлу (например "movies.txt")
     * @return true если успешно
     */
    public static boolean exportToTxt(ObservableList<MovieDto> movies, String filePath) {
        try (FileWriter writer = new FileWriter(filePath, java.nio.charset.StandardCharsets.UTF_8)) {

            // Заголовок
            writer.write("=== МОЯ КОЛЛЕКЦИЯ ФИЛЬМОВ ===\n");
            writer.write(String.format("Всего фильмов: %d\n", movies.size()));
            writer.write(String.format("Экспорт создан: %s\n\n",
                    java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss"))));
            writer.write("=".repeat(80));
            writer.write("\n\n");

            // Фильмы
            for (int i = 0; i < movies.size(); i++) {
                MovieDto movie = movies.get(i);
                writeMovie(writer, movie, i + 1);
                writer.write("\n");
            }

            writer.flush();
            return true;

        } catch (IOException e) {
            System.err.println("Ошибка экспорта: " + e.getMessage());
            return false;
        }
    }

    private static void writeMovie(FileWriter writer, MovieDto movie, int index) throws IOException {
        writer.write(String.format("%d. %s\n", index, movie.getTitle()));
        writer.write(String.format("   Год: %d | IMDb: %.1f | Ваш рейтинг: %d\n",
                movie.getReleaseYear(), movie.getRating(), movie.getPersonalRating()));
        writer.write(String.format("   Жанр: %s | Статус: %s\n",
                movie.getGenre().name(), movie.getStatus().name()));

        if (!movie.getDescription().trim().isEmpty()) {
            writer.write("   Описание: " + movie.getDescription().trim() + "\n");
        }

        writer.write("-".repeat(50));
        writer.write("\n");
    }

    /**
     * Экспорт с выбором файла через FileChooser
     */
    public static File exportWithDialog(ObservableList<MovieDto> movies) {
        var chooser = new javafx.stage.FileChooser();
        chooser.setTitle("Экспорт фильмов");
        chooser.getExtensionFilters().add(
                new javafx.stage.FileChooser.ExtensionFilter("TXT файлы (*.txt)", "*.txt")
        );
        chooser.setInitialFileName("movies_" + java.time.LocalDate.now() + ".txt");

        var parentStage = new javafx.stage.Stage();
        File file = chooser.showSaveDialog(parentStage);

        if (file != null) {
            if (!file.getName().endsWith(".txt")) {
                file = new File(file.getPath() + ".txt");
            }
            exportToTxt(movies, file.getPath());
        }

        return file;
    }
}