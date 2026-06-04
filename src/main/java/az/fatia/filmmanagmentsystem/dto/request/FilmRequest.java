package az.fatia.filmmanagmentsystem.dto.request;

import az.fatia.filmmanagmentsystem.enums.Genre;

public record FilmRequest(

        String title,
        String description,
        Integer releaseYear,
        Integer duration,
        String language,
        Genre genre,
        String imdbId
) {

}
