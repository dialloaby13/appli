package com.appli.controller;

import com.appli.dto.request.ClientRequest;
import com.appli.dto.response.ClientResponse;
import com.appli.services.ClientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/clients")
@RequiredArgsConstructor
@Tag(
        name = "Clients",
        description = "API de gestion des clients"
)
public class ClientController {
    private final ClientService clientService;

    @PostMapping
    @Operation(
            summary = "Créer un client",
            description = "Permet d'enregistrer un nouveau client."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Client créé avec succès"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Données invalides"
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Email déjà utilisé"
            )
    })
    public ResponseEntity<ClientResponse> createClient(
            @Valid @RequestBody ClientRequest request
    ) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(clientService.addClient(request));
    }


    @GetMapping
    @Operation(
            summary = "Lister les clients",
            description = "Récupérer la liste de tous les clients."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Liste des clients récupérée"
    )
    public ResponseEntity<List<ClientResponse>> getClients() {

        return ResponseEntity.ok(clientService.getClients());
    }


    @GetMapping("/{id}")
    @Operation(
            summary = "Rechercher un client",
            description = "Récupérer un client à partir de son identifiant."
    )
    public ResponseEntity<ClientResponse> getClientById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                clientService.getClientById(id)
        );
    }


    @PutMapping("/{id}")
    @Operation(
            summary = "Modifier un client",
            description = "Modifier les informations d'un client existant."
    )
    public ResponseEntity<ClientResponse> updateClient(
            @PathVariable Long id,
            @Valid @RequestBody ClientRequest request
    ) {

        return ResponseEntity.ok(
                clientService.updateClient(id, request)
        );
    }


    @DeleteMapping("/{id}")
    @Operation(
            summary = "Supprimer un client",
            description = "Supprimer un client sans commandes associées."
    )
    @ApiResponse(
            responseCode = "204",
            description = "Client supprimé"
    )
    public ResponseEntity<Void> deleteClient(
            @PathVariable Long id
    ) {

        clientService.deleteClient(id);

        return ResponseEntity.noContent().build();
    }

}
