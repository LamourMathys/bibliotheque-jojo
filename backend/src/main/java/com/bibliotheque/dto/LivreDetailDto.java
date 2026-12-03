package com.bibliotheque.dto;

public record LivreDetailDto(
        String titre,
        String slug,
        String auteur,
        Integer anneeParution,
        String resume,
        String image
) {
}
