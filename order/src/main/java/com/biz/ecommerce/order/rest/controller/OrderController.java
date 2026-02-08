package com.biz.ecommerce.order.rest.controller;
import com.biz.ecommerce.common_lib.dto.OrderRequest;
import com.biz.ecommerce.order.service.impl.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<String> createOrder(
            @RequestBody OrderRequest request,
            @RequestHeader("X-Correlation-Id") String correlationId) {

        String orderId = orderService.createOrder(request, correlationId);
        return ResponseEntity.ok(orderId);
    }
}
