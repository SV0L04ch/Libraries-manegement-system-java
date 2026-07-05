package ru.library.libhub.service;

import ru.library.libhub.model.Library;
import ru.library.libhub.repository.LibraryRepository;
import org.springframework.stereotype.Service;

@Service
public class LibraryService extends BaseService<Library, Long> {
    public LibraryService(LibraryRepository repository) {
        super(repository);
    }
}
