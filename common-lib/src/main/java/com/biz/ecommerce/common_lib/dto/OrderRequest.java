package com.biz.ecommerce.common_lib.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequest {

    @NotNull
    private String customerId;

    @NotNull
    private BigDecimal totalAmount;

    @NotEmpty
    private List<OrderItemRequest> items;

    public static class OrderItemRequest {

        @NotNull
        private String productId;

        private int quantity;
    }


}
