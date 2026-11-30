package com.appli.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Informations nécessaires pour créer un client")
public record ClientRequest(
        @Schema(
                description = "Prénom du client",
                example = "Aby",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "Le prénom est obligatoire")
        @Size(max = 150)
        String firstName,

        @Schema(
                description = "Nom du client",
                example = "DIALLO"
        )
        @NotBlank(message = "Le nom est obligatoire")
        @Size(max = 150)
        String lastName,

        @Schema(
                description = "Adresse email du client",
                example = "aby-diallo@gmail.com"
        )
        @NotBlank(message = "L'email est obligatoire")
        @Email(message = "Email invalide")
        String email,

        @Schema(
                description = "Adresse postale",
                example = "Dakar, Sénégal"
        )
        @Size(max = 255)
        String address
        ) { }
