package com.bibliotheque.dto;

public record LivreListeDto(
        String titre,
        String slug,
        String auteur,
        String image
) {
}
