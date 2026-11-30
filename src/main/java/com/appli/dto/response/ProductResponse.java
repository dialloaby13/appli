package com.appli.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(
        description = "Informations retournées lors de la consultation d'un produit"
)
public record ProductResponse(

        @Schema(
                description = "Identifiant unique du produit",
                example = "1"
        )
        Long id,

        @Schema(
                description = "Nom du produit",
                example = "Ordinateur portable"
        )
        String name,

        @Schema(
                description = "Description détaillée du produit",
                example = "Ordinateur portable avec 16 Go de RAM et SSD 512 Go"
        )
        String description,

        @Schema(
                description = "Prix unitaire du produit en euros",
                example = "899.99"
        )
        BigDecimal price,

        @Schema(
                description = "Quantité disponible en stock",
                example = "10"
        )
        int stock,

        @Schema(
                description = "Référence commerciale unique du produit",
                example = "PC-001"
        )
        String reference

) {}