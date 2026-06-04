package az.fatia.filmmanagmentsystem.controller;

import az.fatia.filmmanagmentsystem.dto.request.FilmRequest;
import az.fatia.filmmanagmentsystem.dto.response.FilmResponse;
import az.fatia.filmmanagmentsystem.search.SearchFilter;
import az.fatia.filmmanagmentsystem.service.impl.FilmServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/films")
public class FilmController {

    private final FilmServiceImpl filmService;


    @PostMapping()
    public ResponseEntity<String> save(@RequestBody FilmRequest request) {
        filmService.save(request);
        return ResponseEntity.ok().body("Film saved successfully");
    }

    @GetMapping("/{id}")
    public FilmResponse findById(@PathVariable Long id) {
        return filmService.findById(id);
    }

    @GetMapping()
    public List<FilmResponse> findAll() {
        return filmService.findAll();
    }

    @GetMapping("/search")
    public ResponseEntity<List<FilmResponse>> findBySearch(@RequestBody SearchFilter filter) {
        return ResponseEntity.ok(filmService.findAllBySearch(filter));
    }


}


