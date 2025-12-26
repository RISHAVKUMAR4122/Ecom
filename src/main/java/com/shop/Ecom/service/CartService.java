package com.shop.Ecom.service;





import com.shop.Ecom.model.Cart;

import java.util.List;



public interface CartService {

    public Cart saveCart(Integer productId, Integer userId);

    public List<Cart> getCartsByUser(Integer userId);

    public Integer getCountCart(Integer userId);

    public void updateQuantity(String sy, Integer cid);

}