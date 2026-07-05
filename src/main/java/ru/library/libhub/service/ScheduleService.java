package ru.library.libhub.service;

import ru.library.libhub.model.Schedule;
import ru.library.libhub.repository.ScheduleRepository;
import org.springframework.stereotype.Service;

@Service
public class ScheduleService extends BaseService<Schedule, Long> {
    public ScheduleService(ScheduleRepository repository) {
        super(repository);
    }
}
