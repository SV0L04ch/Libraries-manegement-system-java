package ru.library.libhub.service;

import org.springframework.stereotype.Service;
import ru.library.libhub.model.Fine;
import ru.library.libhub.repository.FineRepository;
import java.util.List;

@Service
public class FineService extends BaseService<Fine, Long> {
    private final FineRepository fineRepository;

    public FineService(FineRepository fineRepository) {
        super(fineRepository);
        this.fineRepository = fineRepository;
    }

    public List<Fine> getFinesByReaderId(Long readerId) {
        return fineRepository.findByReaderId(readerId);
    }
}
