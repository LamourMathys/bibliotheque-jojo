package com.bibliotheque.service;

import com.bibliotheque.dto.LivreDetailDto;
import com.bibliotheque.dto.LivreListeDto;
import com.bibliotheque.entity.Livre;
import com.bibliotheque.repository.LivreRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class LivreService {

    private final LivreRepository livreRepository;

    public LivreService(LivreRepository livreRepository) {
        this.livreRepository = livreRepository;
    }

    /** Returns all books mapped to their list summary DTO. */
    public List<LivreListeDto> listerLivres() {
        return livreRepository.findAll()
                .stream()
                .map(this::toListeDto)
                .toList();
    }

    /** Returns a single book's details by slug or throws if not found. */
    public LivreDetailDto trouverParSlug(String slug) {
        return livreRepository.findBySlug(slug)
                .map(this::toDetailDto)
                .orElseThrow(() -> new RessourceIntrouvableException("Livre introuvable pour le slug : " + slug));
    }

    private LivreListeDto toListeDto(Livre livre) {
        return new LivreListeDto(
                livre.getTitre(),
                livre.getSlug(),
                livre.getAuteur(),
                livre.getImage()
        );
    }

    private LivreDetailDto toDetailDto(Livre livre) {
        return new LivreDetailDto(
                livre.getTitre(),
                livre.getSlug(),
                livre.getAuteur(),
                livre.getAnneeParution(),
                livre.getResume(),
                livre.getImage()
        );
    }
}
