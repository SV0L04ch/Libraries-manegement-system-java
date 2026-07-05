package ru.library.libhub.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.library.libhub.model.Fine;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FineRepository extends JpaRepository<Fine, Long> {
    @Query("SELECT f FROM Fine f WHERE f.loan.reader.id = :readerId")
    List<Fine> findByReaderId(@Param("readerId") Long readerId);
}
