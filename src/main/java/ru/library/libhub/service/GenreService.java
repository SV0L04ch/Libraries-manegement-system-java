package ru.library.libhub.service;

import ru.library.libhub.model.Genre;
import ru.library.libhub.repository.GenreRepository;
import org.springframework.stereotype.Service;

@Service
public class GenreService extends BaseService<Genre, Long> {
    public GenreService(GenreRepository repository) {
        super(repository);
    }
}
