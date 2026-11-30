package com.appli.services;

import com.appli.dto.request.OrderItemRequest;
import com.appli.dto.request.OrderRequest;
import com.appli.dto.response.OrderResponse;
import com.appli.entity.*;
import com.appli.exception.BusinessException;
import com.appli.exception.ResourceNotFoundException;
import com.appli.mapper.OrderMapper;
import com.appli.repository.ClientRepository;
import com.appli.repository.OrderRepository;
import com.appli.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final ClientRepository clientRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;

    public OrderResponse createOrder(OrderRequest request) {

        Client client = clientRepository.findById(request.clientId())
                .orElseThrow(() -> new ResourceNotFoundException("Client introuvable"));

        Order order = new Order();

        order.setClient(client);
        order.setDateOrder(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);

        BigDecimal total = BigDecimal.ZERO;

        for (OrderItemRequest item : request.items()) {

            Product product = productRepository.findById(item.productId())
                    .orElseThrow(() -> new ResourceNotFoundException("Produit introuvable : " + item.productId()));

            if (item.quantity() <= 0) {
                throw new BusinessException("La quantité doit être supérieure à zéro.");
            }

            if (product.getStock() < item.quantity()) {
                throw new BusinessException("Stock insuffisant pour : " + product.getName());
            }

            BigDecimal subtotal = product.getPrice()
                    .multiply(BigDecimal.valueOf(item.quantity()));

            OrderDetail detail = new OrderDetail();

            detail.setProduct(product);
            detail.setQuantity(item.quantity());

            // Conservation du prix au moment de la commande
            detail.setPrice(product.getPrice());

            order.addOrderDetail(detail);

            product.setStock(product.getStock() - item.quantity());

            total = total.add(subtotal);
        }

        order.setTotalPrice(total);

        Order savedOrder = orderRepository.save(order);

        return orderMapper.toResponse(savedOrder);
    }


    @Transactional(readOnly = true)
    public List<OrderResponse> getOrders() {

        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toResponse)
                .toList();
    }


    @Transactional(readOnly = true)
    public OrderResponse getOrderById(Long id) {

        return orderMapper.toResponse(findOrder(id));
    }


    @Transactional(readOnly = true)
    public List<OrderResponse> getOrdersByClient(Long clientId) {

        if (!clientRepository.existsById(clientId)) {
            throw new ResourceNotFoundException(
                    "Client introuvable : " + clientId
            );
        }

        return orderRepository.findByClientId(clientId)
                .stream()
                .map(orderMapper::toResponse)
                .toList();
    }


    public OrderResponse updateOrderStatus(
            Long id,
            OrderStatus status
    ) {

        Order order = findOrder(id);

        if (order.getStatus() == OrderStatus.CANCELLED ||
                order.getStatus() == OrderStatus.DELIVERED) {

            throw new BusinessException(
                    "Cette commande ne peut plus être modifiée."
            );
        }

        order.setStatus(status);

        return orderMapper.toResponse(
                orderRepository.save(order)
        );
    }


    public void cancelOrder(Long id) {

        Order order = findOrder(id);

        if (order.getStatus() == OrderStatus.SHIPPED ||
                order.getStatus() == OrderStatus.DELIVERED ||
                order.getStatus() == OrderStatus.CANCELLED) {

            throw new BusinessException(
                    "Cette commande ne peut pas être annulée."
            );
        }

        // Restitution du stock
        for (OrderDetail detail : order.getOrderDetails()) {

            Product product = detail.getProduct();

            product.setStock(
                    product.getStock() + detail.getQuantity()
            );
        }

        order.setStatus(OrderStatus.CANCELLED);

        orderRepository.save(order);
    }


    private Order findOrder(Long id) {

        return orderRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Commande introuvable : " + id
                        )
                );
    }
}