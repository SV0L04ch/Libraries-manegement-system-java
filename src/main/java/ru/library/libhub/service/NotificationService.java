package ru.library.libhub.service;

import ru.library.libhub.model.Notification;
import ru.library.libhub.repository.NotificationRepository;
import org.springframework.stereotype.Service;

@Service
public class NotificationService extends BaseService<Notification, Long> {
    public NotificationService(NotificationRepository repository) {
        super(repository);
    }
}
