package ru.library.libhub.service;

import ru.library.libhub.model.Newspaper;
import ru.library.libhub.repository.NewspaperRepository;
import org.springframework.stereotype.Service;

@Service
public class NewspaperService extends BaseService<Newspaper, Long> {
    public NewspaperService(NewspaperRepository repository) {
        super(repository);
    }
}
