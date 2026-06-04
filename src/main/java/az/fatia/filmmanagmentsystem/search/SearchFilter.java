package az.fatia.filmmanagmentsystem.search;


import az.fatia.filmmanagmentsystem.enums.Genre;
import lombok.Data;

@Data
public class SearchFilter {

    private String title;
    private String description;
    private Integer fromReleaseYear;
    private Integer toReleaseYear;
    private Integer fromDuration;
    private Integer toDuration;
    private String language;
    private String imdbId;
    private Genre genre;
}
