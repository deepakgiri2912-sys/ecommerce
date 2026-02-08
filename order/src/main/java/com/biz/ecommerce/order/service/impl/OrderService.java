package com.biz.ecommerce.order.service.impl;

import com.biz.ecommerce.common_lib.dto.OrderRequest;
import com.biz.ecommerce.order.entity.OrderEntity;
import com.biz.ecommerce.order.enums.OrderStatus;
import com.biz.ecommerce.order.event.OrderEventPublisher;
import com.biz.ecommerce.order.repo.OrderRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderEventPublisher eventPublisher;

    @Transactional
    public String createOrder(OrderRequest request, String correlationId) {

        OrderEntity order = new OrderEntity();
        order.setOrderId(UUID.randomUUID().toString());
        order.setCustomerId(request.getCustomerId());
        order.setStatus(OrderStatus.CREATED);
        order.setTotalAmount(request.getTotalAmount());
        order.setCreatedAt(Instant.now());

        orderRepository.save(order);

        eventPublisher.publishOrderCreated(order, request, correlationId);

        return order.getOrderId();
    }
}
