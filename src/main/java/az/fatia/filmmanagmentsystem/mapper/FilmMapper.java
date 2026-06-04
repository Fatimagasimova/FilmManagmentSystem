package az.fatia.filmmanagmentsystem.mapper;

import az.fatia.filmmanagmentsystem.dto.request.FilmRequest;
import az.fatia.filmmanagmentsystem.dto.response.FilmResponse;
import az.fatia.filmmanagmentsystem.entity.Film;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface FilmMapper {

    FilmResponse toDto(Film film);

    Film toEntity(FilmRequest filmrequest);
}
