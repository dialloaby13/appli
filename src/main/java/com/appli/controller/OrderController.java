package com.appli.controller;

import com.appli.dto.request.OrderRequest;
import com.appli.dto.response.OrderResponse;
import com.appli.entity.OrderStatus;
import com.appli.services.OrderService;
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
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
@Tag(
        name = "Orders",
        description = "API de gestion des commandes"
)
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @Operation(
            summary = "Créer une commande",
            description = """
            Créer une commande pour un client.
            Le stock est vérifié et mis à jour automatiquement.
            """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Commande créée"),
            @ApiResponse(responseCode = "400", description = "Stock insuffisant ou données invalides"),
            @ApiResponse(responseCode = "404", description = "Client ou produit introuvable")
    })
    public ResponseEntity<OrderResponse> createOrder(
            @Valid @RequestBody OrderRequest request
    ) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(orderService.createOrder(request));
    }


    @GetMapping
    @Operation(
            summary = "Lister les commandes",
            description = "Récupérer toutes les commandes."
    )
    public ResponseEntity<List<OrderResponse>> getOrders() {

        return ResponseEntity.ok(
                orderService.getOrders()
        );
    }


    @GetMapping("/{id}")
    @Operation(
            summary = "Détail d'une commande",
            description = "Récupérer une commande par son identifiant."
    )
    public ResponseEntity<OrderResponse> getOrderById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                orderService.getOrderById(id)
        );
    }


    @GetMapping("/client/{clientId}")
    @Operation(
            summary = "Commandes d'un client",
            description = "Récupérer toutes les commandes d'un client."
    )
    public ResponseEntity<List<OrderResponse>> getOrdersByClient(
            @PathVariable Long clientId
    ) {

        return ResponseEntity.ok(
                orderService.getOrdersByClient(clientId)
        );
    }


    @PatchMapping("/{id}/status")
    @Operation(
            summary = "Modifier le statut d'une commande",
            description = "Mettre à jour le statut d'une commande."
    )
    public ResponseEntity<OrderResponse> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status
    ) {

        return ResponseEntity.ok(
                orderService.updateOrderStatus(id, status)
        );
    }


    @PatchMapping("/{id}/cancel")
    @Operation(
            summary = "Annuler une commande",
            description = "Annuler une commande et restituer le stock."
    )
    public ResponseEntity<Void> cancelOrder(
            @PathVariable Long id
    ) {

        orderService.cancelOrder(id);

        return ResponseEntity.noContent().build();
    }
}