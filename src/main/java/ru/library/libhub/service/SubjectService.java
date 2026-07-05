package ru.library.libhub.service;

import ru.library.libhub.model.Subject;
import ru.library.libhub.repository.SubjectRepository;
import org.springframework.stereotype.Service;

@Service
public class SubjectService extends BaseService<Subject, Long> {
    public SubjectService(SubjectRepository repository) {
        super(repository);
    }
}
