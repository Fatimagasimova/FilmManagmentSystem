package az.fatia.filmmanagmentsystem.service;


import az.fatia.filmmanagmentsystem.dto.request.FilmRequest;
import az.fatia.filmmanagmentsystem.dto.response.FilmResponse;
import az.fatia.filmmanagmentsystem.search.SearchFilter;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface FilmService {

    ResponseEntity<String> save(FilmRequest request);

    FilmResponse findById(Long id);

    List<FilmResponse> findAll();

    List<FilmResponse> findAllBySearch(SearchFilter filter);


}
