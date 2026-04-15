package store.moviestorage.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.stage.Stage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import store.moviestorage.dto.MovieDto;
import store.moviestorage.entity.Genre;
import store.moviestorage.entity.Status;
import store.moviestorage.service.MovieService;

import java.net.URL;
import java.util.ResourceBundle;

@Component
@RequiredArgsConstructor
public class AddMovieController implements Initializable {

    @FXML private TextField titleField;
    @FXML private TextArea descriptionField;
    @FXML private Spinner<Integer> releaseYearSpinner;
    @FXML private Spinner<Double> ratingSpinner;
    @FXML private Spinner<Integer> personalRatingSpinner;
    @FXML private ComboBox<String> statusComboBox;
    @FXML private ComboBox<String> genreComboBox;

    private final MovieService movieService;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        releaseYearSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1900, 2026, 2026));
        ratingSpinner.setValueFactory(new SpinnerValueFactory.DoubleSpinnerValueFactory(0.0, 10.0, 5.0, 0.1));
        personalRatingSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, 5));

        titleField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.length() > 100) {
                titleField.setText(oldValue);
            }
        });

        descriptionField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.length() > 500) {
                descriptionField.setText(oldValue);
            }
        });

        statusComboBox.setValue(statusComboBox.getItems().getFirst());
        genreComboBox.setValue(genreComboBox.getItems().getFirst());
    }

    public void handleSave(ActionEvent actionEvent) {
        MovieDto movie;
        try {
            movie = new MovieDto(
                    titleField.getText(),
                    descriptionField.getText(),
                    releaseYearSpinner.getValue(),
                    ratingSpinner.getValue(),
                    personalRatingSpinner.getValue(),
                    Status.valueOf(statusComboBox.getValue()),
                    Genre.valueOf(genreComboBox.getValue())
            );
        }
        catch (NullPointerException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Ошибка ввода");
            alert.setContentText("Заполните все поля");
            alert.showAndWait();
            return;
        }
        catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Ошибка ввода");
            alert.setContentText("Неправильно введены численные значения");
            alert.showAndWait();
            return;
        }

        if (movieService.isMovieExist(movie.getTitle())) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Ошибка сохранения");
            alert.setContentText("Фильм с таким именем уже существует");
            alert.showAndWait();
        }
        else {
            movieService.addMovie(movie);
            handleCancel(actionEvent);
        }
    }

    public void handleCancel(ActionEvent actionEvent) {
        Node source = (Node)  actionEvent.getSource();
        Stage stage  = (Stage) source.getScene().getWindow();
        stage.close();
    }
}
