package ru.library.libhub.service;

import ru.library.libhub.model.Event;
import ru.library.libhub.repository.EventRepository;
import org.springframework.stereotype.Service;

@Service
public class EventService extends BaseService<Event, Long> {
    public EventService(EventRepository repository) {
        super(repository);
    }
}
