package store.moviestorage.controller;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import store.moviestorage.dto.MovieDto;
import store.moviestorage.entity.Status;
import store.moviestorage.service.MovieService;
import store.moviestorage.util.SpringFxmlLoader;

import java.net.URL;
import java.util.ResourceBundle;

@Slf4j
@Component
@RequiredArgsConstructor
public class MainController implements Initializable {

    private final SpringFxmlLoader fxmlLoader;
    private final MovieService service;

    @FXML private TableView<MovieDto> moviesTable;

    @FXML private TableColumn<MovieDto, String> titleColumn;
    @FXML private TableColumn<MovieDto, Integer> yearColumn;
    @FXML private TableColumn<MovieDto, Double> ratingColumn;
    @FXML private TableColumn<MovieDto, Integer> personalRatingColumn;
    @FXML private TableColumn<MovieDto, Status> statusColumn;
    @FXML private TableColumn<MovieDto, Void> actionsColumn;

    @FXML private TextField searchField;

    private final ObservableList<MovieDto> movieList = FXCollections.observableArrayList();
    private final FilteredList<MovieDto> filteredList = new FilteredList<>(movieList, p -> true);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        updateList();
        moviesTable.setItems(filteredList);

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue.length() > 100) {
                searchField.setText(oldValue);
            }
            if (!newValue.isEmpty()) {
                filteredList.setPredicate(movie -> movie.getTitle().toLowerCase().contains(newValue.toLowerCase()));
            }
            else {
                filteredList.setPredicate(movie -> true);
            }
        });

        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        yearColumn.setCellValueFactory(new PropertyValueFactory<>("releaseYear"));
        ratingColumn.setCellValueFactory(new PropertyValueFactory<>("rating"));
        personalRatingColumn.setCellValueFactory(new PropertyValueFactory<>("personalRating"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        actionsColumn.setCellFactory((param) -> new TableCell<>() {
            @Override
            protected void updateItem(Void unused, boolean b) {
                Button editButton = getButton();

                Button deleteButton = new Button("Удалить");
                deleteButton.setOnAction((event) -> {
                    service.deleteMovie(movieList.get(getIndex()));
                    Platform.runLater(() -> {
                        updateList();
                    });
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
    public void handleSearch(ActionEvent event) {
    }

    @FXML
    public void clearFilters(ActionEvent event) {
        searchField.clear();
    }

    @FXML
    public void handleExport(ActionEvent event) {
    }

    public void updateList() {
        movieList.clear();
        movieList.addAll(service.getMovies());
    }
}