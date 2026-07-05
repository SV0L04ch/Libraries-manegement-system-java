package ru.library.libhub.service;

import ru.library.libhub.model.Reader;
import ru.library.libhub.repository.ReaderRepository;
import org.springframework.stereotype.Service;

@Service
public class ReaderService extends BaseService<Reader, Long> {
    public ReaderService(ReaderRepository repository) {
        super(repository);
    }
}
