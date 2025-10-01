package com.example.demo.ServiceInf;

import java.util.List;

import com.example.demo.Payload.OrderDetailsDTO;
import com.example.demo.Payload.OrderRequestDTO;
import com.example.demo.Payload.OrderResponseDTO;

public interface OrderService {
	 OrderResponseDTO createOrder(OrderRequestDTO dto);

	    // Get single order with user & product details
	    OrderDetailsDTO getOrderById(Long id);

	    // Get all orders with user & product details
	    List<OrderDetailsDTO> getAllOrders();

	    // Delete order by id
	    void deleteOrder(Long id);
}
