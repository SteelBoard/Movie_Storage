package store.moviestorage.entity;

public enum Genre {
    ACTION,
    COMEDY,
    DRAMA,
    ROMANCE,
    THRILLER,
    HORROR,
    SCI_FI,
    FANTASY,
    ADVENTURE,
    CRIME,
    MYSTERY,
    HISTORICAL,
    WESTERN,
    WAR,
    SPORTS,
    DOCUMENTARY,
    FAMILY,
    CHILDREN,
    MUSICAL,
    BIOGRAPHY,
    ANIME,
    NOIR,
    POLITICAL,
    SUPERHERO,
    ROMANTIC_COMEDY;

    @Override
    public String toString() {
        return this.name();
    }
}
