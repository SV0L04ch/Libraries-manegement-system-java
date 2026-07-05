package ru.library.libhub.service;

import org.springframework.stereotype.Service;
import ru.library.libhub.model.Magazine;
import ru.library.libhub.repository.MagazineRepository;

@Service
public class MagazineService extends BaseService<Magazine, Long> {
    public MagazineService(MagazineRepository repository) {
        super(repository);
    }
}
