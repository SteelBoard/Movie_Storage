package store.moviestorage;

import javafx.application.Application;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringStorageApplication {

    public static void main(String[] args) {
        Application.launch(FxStorageApplication.class, args);
    }

}
