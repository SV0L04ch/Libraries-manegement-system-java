package ru.library.libhub.service;

import ru.library.libhub.model.Staff;
import ru.library.libhub.repository.StaffRepository;
import org.springframework.stereotype.Service;

@Service
public class StaffService extends BaseService<Staff, Long> {
    public StaffService(StaffRepository repository) {
        super(repository);
    }
}
