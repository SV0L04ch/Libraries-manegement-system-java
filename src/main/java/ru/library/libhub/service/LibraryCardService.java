package ru.library.libhub.service;

import org.springframework.stereotype.Service;
import ru.library.libhub.model.LibraryCard;
import ru.library.libhub.repository.LibraryCardRepository;

@Service
public class LibraryCardService extends BaseService<LibraryCard, Long> {
    public LibraryCardService(LibraryCardRepository repository) {
        super(repository);
    }

    public LibraryCard findByCardNumber(String cardNumber) {
        return ((LibraryCardRepository) repository).findByCardNumber(cardNumber);
    }
}
