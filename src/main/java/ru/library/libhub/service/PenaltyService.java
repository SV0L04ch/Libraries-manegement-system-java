package ru.library.libhub.service;

import ru.library.libhub.model.Penalty;
import ru.library.libhub.repository.PenaltyRepository;
import org.springframework.stereotype.Service;

@Service
public class PenaltyService extends BaseService<Penalty, Long> {
    public PenaltyService(PenaltyRepository repository) {
        super(repository);
    }
}
