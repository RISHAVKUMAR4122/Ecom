package com.shop.Ecom.repository;

import java.util.List;


import com.shop.Ecom.model.ProductOrder;
import org.springframework.data.jpa.repository.JpaRepository;



public interface ProductOrderRepository extends JpaRepository<ProductOrder, Integer> {

    List<ProductOrder> findByUserId(Integer userId);

    ProductOrder findByOrderId(String orderId);

}
