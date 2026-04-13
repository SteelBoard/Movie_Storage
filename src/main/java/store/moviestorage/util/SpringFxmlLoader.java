package store.moviestorage.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;
import store.moviestorage.controller.EditMovieController;
import store.moviestorage.dto.MovieDto;

@Component
public class SpringFxmlLoader {
    private final ConfigurableApplicationContext context;

    public SpringFxmlLoader(ConfigurableApplicationContext context) {
        this.context = context;
    }

    public Parent load(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            loader.setControllerFactory(context::getBean);
            return loader.load();
        } catch (Exception e) {
            throw new RuntimeException("Ошибка загрузки " + fxmlPath, e);
        }
    }

    public Parent loadEdit(String fxmlPath, MovieDto movieDto) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            loader.setControllerFactory(context::getBean);
            EditMovieController controller = context.getBean(EditMovieController.class);
            controller.setMovie(movieDto);
            loader.setController(controller);
            return loader.load();
        } catch (Exception e) {
            throw new RuntimeException("Ошибка загрузки " + fxmlPath, e);
        }
    }
}