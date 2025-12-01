package com.example.stripe.dto;

import lombok.Data;

@Data
public class CreatePaymentDTO {

		private int quantity;
		private String currency;
		private String productName;
		private int unitAmount;
	
	
}
