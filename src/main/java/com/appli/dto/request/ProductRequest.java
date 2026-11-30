package com.appli.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Schema(description = "Informations nécessaires pour créer un produit")
public record ProductRequest(

        @Schema(example = "Ordinateur portable")
        @NotBlank(message = "Le nom du produit est obligatoire")
        String name,

        @Schema(example = "Ordinateur avec 16 Go RAM")
        String description,

        @Schema(example = "899.99")
        @NotNull(message = "Le prix est obligatoire")
        @DecimalMin(value = "0.01", message = "Le prix doit être positif")
        BigDecimal price,

        @Schema(example = "10")
        @Min(value = 0, message = "Le stock ne peut pas être négatif")
        int stock,

        @Schema(example = "PC-001")
        @NotBlank(message = "La référence est obligatoire")
        String reference
) { }
