package com.example.ticketapi;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/films")
public class FilmController {

    private final FilmRepository repository;

    public FilmController(FilmRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Film> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Film add(@RequestBody Film film) {
        return repository.save(film);
    }
}
