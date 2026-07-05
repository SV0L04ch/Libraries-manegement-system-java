package ru.library.libhub.service;

import ru.library.libhub.model.Publisher;
import ru.library.libhub.repository.PublisherRepository;
import org.springframework.stereotype.Service;

@Service
public class PublisherService extends BaseService<Publisher, Long> {
    public PublisherService(PublisherRepository repository) {
        super(repository);
    }
}
