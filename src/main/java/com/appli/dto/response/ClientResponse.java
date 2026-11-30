package com.appli.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        description = "Informations retournées lors de la consultation d'un client"
)
public record ClientResponse(

        @Schema(
                description = "Identifiant unique du client",
                example = "1"
        )
        Long id,

        @Schema(
                description = "Prénom du client",
                example = "Aby"
        )
        String firstName,

        @Schema(
                description = "Nom du client",
                example = "DIALLO"
        )
        String lastName,

        @Schema(
                description = "Adresse email du client",
                example = "aby-diallo@gmail.com"
        )
        String email,

        @Schema(
                description = "Adresse postale du client",
                example = "12 AVENUE CHEIKH ANTA DIOP, 12500 DAKAR, Sénégal"
        )
        String address

) {}