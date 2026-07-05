package ru.library.libhub.service;

import ru.library.libhub.model.Waitlist;
import ru.library.libhub.repository.WaitlistRepository;
import org.springframework.stereotype.Service;

@Service
public class WaitlistService extends BaseService<Waitlist, Long> {
    public WaitlistService(WaitlistRepository repository) {
        super(repository);
    }
}
