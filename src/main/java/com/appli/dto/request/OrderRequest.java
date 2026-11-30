package com.appli.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Schema(
        description = "Informations nécessaires pour créer une commande"
)
public record OrderRequest(

        @Schema(
                description = "Identifiant du client qui passe la commande",
                example = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull(message = "Le client est obligatoire")
        Long clientId,

        @Schema(
                description = "Liste des produits et quantités commandées"
        )
        @NotEmpty(message = "La commande doit contenir au moins un produit")
        @Valid
        List<OrderItemRequest> items
) { }
