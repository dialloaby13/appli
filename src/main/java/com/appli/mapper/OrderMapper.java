package com.appli.mapper;

import com.appli.dto.response.OrderDetailResponse;
import com.appli.dto.response.OrderResponse;
import com.appli.entity.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderMapper {

    public OrderResponse toResponse(Order order) {

        List<OrderDetailResponse> items =
                order.getOrderDetails()
                        .stream()
                        .map(detail -> new OrderDetailResponse(
                                detail.getId(),
                                detail.getProduct().getId(),
                                detail.getProduct().getName(),
                                detail.getQuantity(),
                                detail.getPrice(),
                                detail.getSubtotal()
                        ))
                        .toList();

        return new OrderResponse(
                order.getId(),
                order.getDateOrder(),
                order.getStatus(),
                order.getTotalPrice(),
                order.getClient().getId(),
                items
        );
    }
}
