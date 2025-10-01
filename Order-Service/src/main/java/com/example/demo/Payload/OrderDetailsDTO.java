package com.example.demo.Payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDetailsDTO {
	 private Long id;
	    private int quantity;
	    private UserDTO user;
	    private ProductDTO product;
}
