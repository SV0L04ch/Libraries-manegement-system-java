package ru.library.libhub.service;

import ru.library.libhub.model.Review;
import ru.library.libhub.repository.ReviewRepository;
import org.springframework.stereotype.Service;

@Service
public class ReviewService extends BaseService<Review, Long> {
    public ReviewService(ReviewRepository repository) {
        super(repository);
    }
}
