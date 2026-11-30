package com.appli.repository;

import com.appli.entity.Order;
import com.appli.entity.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByClientId(Long clientId);

    List<Order> findByStatus(OrderStatus status);

    List<Order> findByDateOrderBetween(
            LocalDateTime start,
            LocalDateTime end
    );

    Optional<Order> findByIdAndClientId(Long orderId, Long clientId);
}
