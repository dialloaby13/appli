package com.appli.entity;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        description = "Statuts possibles d'une commande",
        enumAsRef = true
)
public enum OrderStatus {

    @Schema(description = "Commande créée, en attente de confirmation")
    PENDING,

    @Schema(description = "Commande confirmée")
    CONFIRMED,

    @Schema(description = "Paiement effectué")
    PAID,

    @Schema(description = "Commande expédiée")
    SHIPPED,

    @Schema(description = "Commande livrée")
    DELIVERED,

    @Schema(description = "Commande annulée")
    CANCELLED
}