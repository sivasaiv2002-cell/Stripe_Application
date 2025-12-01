package com.example.stripe.pojo;

import java.util.List;

import lombok.Data;

@Data
public class CreatePaymentReq {
	
	private String successUrl;
	private String cancleUrl;
	
	private List<LineItem> lineItem;
	
	
	

}
