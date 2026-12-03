package com.bibliotheque.controller;

import com.bibliotheque.dto.LivreDetailDto;
import com.bibliotheque.dto.LivreListeDto;
import com.bibliotheque.service.LivreService;
import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/livres")
@CrossOrigin(origins = "http://localhost:4200")
public class LivreController {

    private final LivreService livreService;

    public LivreController(LivreService livreService) {
        this.livreService = livreService;
    }

    @GetMapping
    public List<LivreListeDto> listerLivres() {
        return livreService.listerLivres();
    }

    @GetMapping("/{slug}")
    public LivreDetailDto trouverParSlug(@PathVariable String slug) {
        return livreService.trouverParSlug(slug);
    }
}
