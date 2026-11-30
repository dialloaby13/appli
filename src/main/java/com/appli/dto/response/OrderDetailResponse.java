package com.appli.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(
        description = "Détail d'un produit appartenant à une commande"
)
public record OrderDetailResponse(

        @Schema(
                description = "Identifiant unique de la ligne de commande",
                example = "1"
        )
        Long id,

        @Schema(
                description = "Identifiant du produit",
                example = "1"
        )
        Long productId,

        @Schema(
                description = "Nom du produit commandé",
                example = "Ordinateur portable"
        )
        String productName,

        @Schema(
                description = "Quantité commandée",
                example = "2"
        )
        int quantity,

        @Schema(
                description = "Prix unitaire au moment de la commande",
                example = "899.99"
        )
        BigDecimal unitPrice,

        @Schema(
                description = "Sous-total de la ligne (prix unitaire × quantité)",
                example = "1799.98"
        )
        BigDecimal subtotal

) {}