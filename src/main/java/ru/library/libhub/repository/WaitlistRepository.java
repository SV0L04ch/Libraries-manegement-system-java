package ru.library.libhub.repository;

import ru.library.libhub.model.Waitlist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WaitlistRepository extends JpaRepository<Waitlist, Long> {
}
