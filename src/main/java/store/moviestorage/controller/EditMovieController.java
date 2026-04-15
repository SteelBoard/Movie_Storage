package store.moviestorage.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.stage.Stage;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;
import store.moviestorage.dto.MovieDto;
import store.moviestorage.entity.Genre;
import store.moviestorage.entity.Status;
import store.moviestorage.service.MovieService;

import java.net.URL;
import java.util.ResourceBundle;

@Component
@RequiredArgsConstructor
public class EditMovieController implements Initializable {

    private final MovieService movieService;
    @Setter
    private MovieDto movie;

    @FXML private TextField titleField;
    @FXML private TextArea descriptionField;
    @FXML private Spinner<Integer> releaseYearSpinner;
    @FXML private Spinner<Double> ratingSpinner;
    @FXML private Spinner<Integer> personalRatingSpinner;
    @FXML private ComboBox<String> statusComboBox;
    @FXML private Button updateButton;
    @FXML private Button cancelButton;
    @FXML private ComboBox<String> genreComboBox;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        updateButton.setOnAction(this::handleUpdate);
        cancelButton.setOnAction(this::handleCancel);

        releaseYearSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1900, 2026, movie.getReleaseYear()));
        ratingSpinner.setValueFactory(new SpinnerValueFactory.DoubleSpinnerValueFactory(0.0, 10.0, movie.getRating(), 0.1));
        personalRatingSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 10, movie.getPersonalRating()));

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

        titleField.setText(movie.getTitle());
        descriptionField.setText(movie.getDescription());
        statusComboBox.setValue(movie.getStatus().toString());
        genreComboBox.setValue(movie.getGenre().toString());
    }

    public void handleCancel(ActionEvent actionEvent) {
        Node source = (Node)  actionEvent.getSource();
        Stage stage  = (Stage) source.getScene().getWindow();
        stage.close();
    }

    public void handleUpdate(ActionEvent actionEvent) {
        if (!titleField.getText().equals(movie.getTitle())) {
            if (movieService.isMovieExist(titleField.getText())) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Ошибка");
                alert.setContentText("Фильм с таким названием уже существует");
                alert.showAndWait();
                return;
            }

            movieService.deleteMovie(movie);
            writeInMovie();
            movieService.addMovie(movie);

            handleCancel(actionEvent);
            return;
        }

        try {
            writeInMovie();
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

        movieService.updateMovie(movie);
        handleCancel(actionEvent);
    }

    private void writeInMovie() {
        movie.setTitle(titleField.getText());
        movie.setDescription(descriptionField.getText());
        movie.setReleaseYear(releaseYearSpinner.getValue());
        movie.setRating(ratingSpinner.getValue());
        movie.setPersonalRating(personalRatingSpinner.getValue());
        movie.setStatus(Status.valueOf(statusComboBox.getValue()));
        movie.setGenre(Genre.valueOf(genreComboBox.getValue()));
    }
}
