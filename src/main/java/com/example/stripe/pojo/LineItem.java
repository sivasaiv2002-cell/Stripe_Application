package com.example.stripe.pojo;

import lombok.Data;

@Data
public class LineItem {

		private int quantity;
		private String currency;
		private String productName;
		private int unitAmount;
	
	
}
