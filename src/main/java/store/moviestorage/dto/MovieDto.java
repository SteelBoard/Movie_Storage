package store.moviestorage.dto;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import store.moviestorage.entity.Genre;
import store.moviestorage.entity.Status;

public class MovieDto {

    private final SimpleStringProperty title;
    private final SimpleStringProperty description;
    private final SimpleIntegerProperty releaseYear;
    private final SimpleDoubleProperty rating;
    private final SimpleIntegerProperty personalRating;
    private final SimpleObjectProperty<Status> status;
    private final SimpleObjectProperty<Genre> genre;

    public MovieDto(String title, String description, int releaseYear, double rating, int personalRating, Status status,  Genre genre) {
        this.title = new SimpleStringProperty(title);
        this.description = new SimpleStringProperty(description);
        this.releaseYear = new SimpleIntegerProperty(releaseYear);
        this.rating = new SimpleDoubleProperty(rating);
        this.personalRating = new SimpleIntegerProperty(personalRating);
        this.status = new SimpleObjectProperty<Status>(status);
        this.genre = new SimpleObjectProperty<>(genre);
    }

    public String getTitle() {
        return title.get();
    }
    public void setTitle(String title) {
        this.title.set(title);
    }

    public String getDescription() {
        return description.get();
    }
    public void setDescription(String description) {
        this.description.set(description);
    }

    public int getReleaseYear() {
        return releaseYear.get();
    }
    public void setReleaseYear(int releaseYear) {
        this.releaseYear.set(releaseYear);
    }

    public double getRating() {
        return rating.get();
    }
    public void setRating(double rating) {
        this.rating.set(rating);
    }

    public int getPersonalRating() {
        return personalRating.get();
    }
    public void setPersonalRating(int personalRating) {
        this.personalRating.set(personalRating);
    }

    public Status getStatus() {
        return status.get();
    }
    public void setStatus(Status status) {
        this.status.set(status);
    }

    public Genre getGenre() {
        return genre.get();
    }

    public void setGenre(Genre genre) {
        this.genre.set(genre);
    }
}
