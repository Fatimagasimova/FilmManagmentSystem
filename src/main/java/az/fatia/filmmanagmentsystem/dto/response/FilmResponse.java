package az.fatia.filmmanagmentsystem.dto.response;

import az.fatia.filmmanagmentsystem.enums.Genre;

public record FilmResponse(
        String title,
        String description,
        Integer releaseYear,
        Integer duration,
        String language,
        Genre genre
) {


}
