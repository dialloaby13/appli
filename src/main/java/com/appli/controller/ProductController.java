package com.appli.controller;

import com.appli.dto.request.ProductRequest;
import com.appli.dto.response.ProductResponse;
import com.appli.services.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/products")
@Tag(
        name = "Products",
        description = "API de gestion du catalogue des produits"
)
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @Operation(
            summary = "Créer un produit",
            description = "Ajouter un nouveau produit au catalogue."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Produit créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "409", description = "Référence déjà utilisée")
    })
    public ResponseEntity<ProductResponse> createProduct(
            @Valid @RequestBody ProductRequest request
    ) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productService.createProduct(request));
    }


    @GetMapping
    @Operation(
            summary = "Lister les produits",
            description = "Récupérer tous les produits du catalogue."
    )
    public ResponseEntity<List<ProductResponse>> getProducts() {

        return ResponseEntity.ok(
                productService.getProducts()
        );
    }


    @GetMapping("/{id}")
    @Operation(
            summary = "Récupérer un produit",
            description = "Rechercher un produit par son identifiant."
    )
    public ResponseEntity<ProductResponse> getProductById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                productService.getProductById(id)
        );
    }


    @PutMapping("/{id}")
    @Operation(
            summary = "Modifier un produit",
            description = "Modifier les informations d'un produit."
    )
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request
    ) {

        return ResponseEntity.ok(
                productService.updateProduct(id, request)
        );
    }


    @DeleteMapping("/{id}")
    @Operation(
            summary = "Supprimer un produit",
            description = "Supprimer un produit qui n'a pas d'historique de commande."
    )
    public ResponseEntity<Void> deleteProduct(
            @PathVariable Long id
    ) {

        productService.deleteProduct(id);

        return ResponseEntity.noContent().build();
    }


    @GetMapping("/search")
    @Operation(
            summary = "Rechercher des produits",
            description = "Rechercher des produits par leur nom."
    )
    public ResponseEntity<List<ProductResponse>> searchProducts(
            @RequestParam String name
    ) {

        return ResponseEntity.ok(
                productService.searchProducts(name)
        );
    }


    @GetMapping("/available")
    @Operation(
            summary = "Lister les produits disponibles",
            description = "Récupérer les produits ayant un stock supérieur à zéro."
    )
    public ResponseEntity<List<ProductResponse>> getAvailableProducts() {

        return ResponseEntity.ok(
                productService.getAvailableProducts()
        );
    }

}
