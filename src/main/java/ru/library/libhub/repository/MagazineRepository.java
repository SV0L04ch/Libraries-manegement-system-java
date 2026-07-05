package ru.library.libhub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.library.libhub.model.Magazine;

public interface MagazineRepository extends JpaRepository<Magazine, Long> {
}
