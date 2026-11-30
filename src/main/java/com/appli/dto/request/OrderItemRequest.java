package com.appli.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Schema(
        description = "Détail d'un produit ajouté à une commande"
)
public record OrderItemRequest(

        @Schema(
                description = "Identifiant du produit à commander",
                example = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotNull
        Long productId,

        @Schema(
                description = "Quantité souhaitée",
                example = "2",
                minimum = "1",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @Min(value = 1, message = "La quantité doit être supérieure à zéro")
        int quantity
) {
}
