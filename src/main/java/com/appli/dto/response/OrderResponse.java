package com.appli.dto.response;

import com.appli.entity.OrderStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(
        description = "Informations détaillées d'une commande"
)
public record OrderResponse(

        @Schema(
                description = "Identifiant unique de la commande",
                example = "1"
        )
        Long id,

        @Schema(
                description = "Date et heure de création de la commande",
                example = "2026-11-30T14:30:00"
        )
        LocalDateTime dateOrder,

        @Schema(
                description = "Statut actuel de la commande",
                example = "PENDING"
        )
        OrderStatus status,

        @Schema(
                description = "Montant total de la commande en euros",
                example = "1799.98"
        )
        BigDecimal totalPrice,

        @Schema(
                description = "Identifiant du client ayant passé la commande",
                example = "1"
        )
        Long clientId,

        @Schema(
                description = "Liste des produits composant la commande"
        )
        List<OrderDetailResponse> items

) {}