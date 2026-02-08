package com.biz.ecommerce.order.repo;

import com.biz.ecommerce.order.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository  extends JpaRepository<OrderEntity,String> {
}
