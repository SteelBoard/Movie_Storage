package store.moviestorage.controller;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.controlsfx.control.RangeSlider;
import org.springframework.stereotype.Component;
import store.moviestorage.dto.MovieDto;
import store.moviestorage.entity.Genre;
import store.moviestorage.entity.Status;
import store.moviestorage.service.MovieService;
import store.moviestorage.util.MovieExporter;
import store.moviestorage.util.SpringFxmlLoader;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.function.Predicate;

@Slf4j
@Component
@RequiredArgsConstructor
public class MainController implements Initializable {

    private final SpringFxmlLoader fxmlLoader;
    private final MovieService service;

    @FXML private TableView<MovieDto> moviesTable;
    @FXML private RangeSlider yearRangeSlider;
    @FXML private Label yearRangeLabel;
    @FXML private ComboBox<String> genreComboBox;

    @FXML private TableColumn<MovieDto, String> titleColumn;
    @FXML private TableColumn<MovieDto, Integer> yearColumn;
    @FXML private TableColumn<MovieDto, Double> ratingColumn;
    @FXML private TableColumn<MovieDto, Integer> personalRatingColumn;
    @FXML private TableColumn<MovieDto, Status> statusColumn;
    @FXML private TableColumn<MovieDto, Void> actionsColumn;
    @FXML private TableColumn<MovieDto, String> genreColumn;

    @FXML private TextField searchField;

    private final ObservableList<MovieDto> movieList = FXCollections.observableArrayList();
    private final FilteredList<MovieDto> filteredList = new FilteredList<>(movieList, p -> true);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        updateList();
        moviesTable.setItems(filteredList);
        moviesTable.getColumns().forEach(column -> {column.setReorderable(false);});

        yearRangeSlider.lowValueProperty().addListener((obs, old, value) -> updateLabel());
        yearRangeSlider.highValueProperty().addListener((obs, old, value) -> updateLabel());



        genreComboBox.setValue(genreComboBox.getItems().getFirst());

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.length() > 100) {
                searchField.setText(oldValue);
                return;
            }
            updatePredicate();
        });

        yearRangeSlider.highValueProperty().addListener((obs, oldValue, newValue) -> {
            updatePredicate();
        });
        yearRangeSlider.lowValueProperty().addListener((obs, oldValue, newValue) -> {
            updatePredicate();
        });

        genreComboBox.valueProperty().addListener((obs, oldValue, newValue) -> {
            updatePredicate();
        });

        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        yearColumn.setCellValueFactory(new PropertyValueFactory<>("releaseYear"));
        ratingColumn.setCellValueFactory(new PropertyValueFactory<>("rating"));
        personalRatingColumn.setCellValueFactory(new PropertyValueFactory<>("personalRating"));
        genreColumn.setCellValueFactory(new PropertyValueFactory<>("genre"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        actionsColumn.setCellFactory((param) -> new TableCell<>() {
            @Override
            protected void updateItem(Void unused, boolean b) {
                if (getTableRow().getItem() == null) {
                    setGraphic(null);
                    return;
                }

                Button editButton = getButton();

                Button deleteButton = new Button("Удалить");
                deleteButton.setOnAction((event) -> {
                    MovieDto movieDto = getTableRow().getItem();
                    service.deleteMovie(movieDto);
                    Platform.runLater(() -> updateList());
                });

                HBox hbox = new HBox();
                hbox.getChildren().addAll(editButton, deleteButton);
                hbox.setSpacing(10);

                this.setGraphic(hbox);
            }

            private Button getButton() {
                Button editButton = new Button("Поменять");
                editButton.setOnAction((event) -> {
                    Stage editMovieStage = new Stage();
                    editMovieStage.initModality(Modality.APPLICATION_MODAL);
                    editMovieStage.setScene(new Scene(fxmlLoader.loadEdit("/view/edit_movie.fxml", movieList.get(getIndex())), 600, 700));
                    editMovieStage.setTitle("Изменить фильм");
                    editMovieStage.setResizable(false);

                    editMovieStage.showAndWait();
                    Platform.runLater(() -> {
                        updateList();
                    });
                });
                return editButton;
            }
        });
    }

    private void updateLabel() {
        yearRangeLabel.setText(String.format("%d–%d",
                (int)yearRangeSlider.getLowValue(),
                (int)yearRangeSlider.getHighValue()));
    }

    private void updatePredicate() {
        Predicate<MovieDto> filterPredicate = movie ->
                        (searchField.getText().isEmpty() || movie.getTitle().toLowerCase().contains(searchField.getText())) &&
                        (genreComboBox.getValue().equals("Без фильтра") || Genre.valueOf(genreComboBox.getValue()).equals(movie.getGenre())) &&
                        (yearRangeSlider.getLowValue() <= movie.getReleaseYear() && movie.getReleaseYear() <= yearRangeSlider.getHighValue());
        filteredList.setPredicate(filterPredicate);
    }


    @FXML
    public void handleAddMovie() {
        Stage addMovieStage = new Stage();
        addMovieStage.initModality(Modality.APPLICATION_MODAL);
        addMovieStage.setScene(new Scene(fxmlLoader.load("/view/add_movie.fxml"), 600, 700));
        addMovieStage.setTitle("➕ Добавить фильм");
        addMovieStage.setResizable(false);
        addMovieStage.showAndWait();
        updateList();
    }

    @FXML
    public void handleExport(ActionEvent event) {
        if (moviesTable.getItems().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Список пуст");
            alert.setTitle("Ошибка");
            alert.showAndWait();
            return;
        }

        File file = MovieExporter.exportWithDialog(moviesTable.getItems());
        if (file != null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Сохранение");
            alert.setContentText("✅ Экспорт сохранён: " + file.getName());
        }
    }

    public void updateList() {
        movieList.clear();
        movieList.addAll(service.getMovies());
    }
}