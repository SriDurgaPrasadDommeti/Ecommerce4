package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Payload.OrderDetailsDTO;
import com.example.demo.Payload.OrderRequestDTO;
import com.example.demo.Payload.OrderResponseDTO;
import com.example.demo.ServiceInf.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
	private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public OrderResponseDTO createOrder(@RequestBody OrderRequestDTO dto) {
        return service.createOrder(dto);
    }

    @GetMapping("/{id}")
    public OrderDetailsDTO getOrder(@PathVariable Long id) {
        return service.getOrderById(id);
    }

    @GetMapping
    public List<OrderDetailsDTO> getAllOrders() {
        return service.getAllOrders();
    }

    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable Long id) {
        service.deleteOrder(id);
    }
}
