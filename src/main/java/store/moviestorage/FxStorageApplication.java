package store.moviestorage;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;
import store.moviestorage.util.SpringFxmlLoader;

public class FxStorageApplication extends Application {

    private ConfigurableApplicationContext applicationContext;

    @Override
    public void init() {
        applicationContext = SpringApplication.run(SpringStorageApplication.class);
    }

    @Override
    public void stop() {
        applicationContext.close();
    }

    @Override
    public void start(Stage stage) throws Exception {
        Scene scene = new Scene(new SpringFxmlLoader(applicationContext).load("/view/main.fxml"));
        stage.setScene(scene);
        stage.show();
    }

    public SpringFxmlLoader getFxmlLoader() {
        return applicationContext.getBean(SpringFxmlLoader.class);
    }

}
