package ru.library.libhub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.library.libhub.model.LibraryCard;

public interface LibraryCardRepository extends JpaRepository<LibraryCard, Long> {
    LibraryCard findByCardNumber(String cardNumber);
}