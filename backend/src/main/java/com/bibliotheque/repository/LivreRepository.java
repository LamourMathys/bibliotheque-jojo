package com.bibliotheque.repository;

import com.bibliotheque.entity.Livre;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivreRepository extends JpaRepository<Livre, Long> {

    Optional<Livre> findBySlug(String slug);
}
