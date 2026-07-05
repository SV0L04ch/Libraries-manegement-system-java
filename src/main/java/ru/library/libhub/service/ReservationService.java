package ru.library.libhub.service;

import ru.library.libhub.model.Reservation;
import ru.library.libhub.repository.ReservationRepository;
import org.springframework.stereotype.Service;

@Service
public class ReservationService extends BaseService<Reservation, Long> {
    public ReservationService(ReservationRepository repository) {
        super(repository);
    }
}
