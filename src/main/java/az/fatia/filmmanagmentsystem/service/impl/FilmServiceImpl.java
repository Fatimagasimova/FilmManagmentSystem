package az.fatia.filmmanagmentsystem.service.impl;

import az.fatia.filmmanagmentsystem.dto.request.FilmRequest;
import az.fatia.filmmanagmentsystem.dto.response.FilmResponse;
import az.fatia.filmmanagmentsystem.entity.Film;
import az.fatia.filmmanagmentsystem.mapper.FilmMapper;
import az.fatia.filmmanagmentsystem.repository.FilmRepository;
import az.fatia.filmmanagmentsystem.search.SearchFilter;
import az.fatia.filmmanagmentsystem.search.SearchSpecification;
import az.fatia.filmmanagmentsystem.service.FilmService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@EnableCaching
public class FilmServiceImpl implements FilmService {

    private final FlexibleRedisStoreImpl redisStore;
    private final FilmRepository filmRepository;
    private final FilmMapper filmMapper;

    private final String BUCKET = "films";


    @Override
    public ResponseEntity<String> save(FilmRequest request) {
        Film film = filmMapper.toEntity(request);
        Film saved = filmRepository.save(film);

        redisStore.delete(BUCKET, "all");

        redisStore.put(BUCKET, saved.getId(), saved);
        return ResponseEntity.ok().body("Film saved successfully");
    }

    @Override
    public FilmResponse findById(Long id) {
        Optional<Film> cachedResponse = redisStore.get(BUCKET, id, Film.class);
        if (cachedResponse.isPresent()) {
            return filmMapper.toDto(cachedResponse.get());
        }

        Film film = filmRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Film not found"));

        redisStore.put(BUCKET, id, film);
        return filmMapper.toDto(film);
    }

    @Override
    public List<FilmResponse> findAllBySearch(SearchFilter filter) {
        SearchSpecification searchSpecification = new SearchSpecification();
        searchSpecification.search(filter);

        List<Film> films = filmRepository.findAll(searchSpecification);

        return films.stream()
                .map(filmMapper::toDto)
                .toList();
    }

    @Override
    public List<FilmResponse> findAll() {
        Optional<Film[]> all = redisStore.get(BUCKET, "all", Film[].class);
        if (all.isPresent()) {
            return Arrays.stream(all.get())
                    .map(filmMapper::toDto)
                    .toList();
        }

        List<Film> list = filmRepository.findAll();

        redisStore.put(BUCKET, "all", list.toArray(new Film[0]));

        List<FilmResponse> filmResponses = list.stream()
                .map(filmMapper::toDto)
                .toList();

        return filmResponses;
    }
}
