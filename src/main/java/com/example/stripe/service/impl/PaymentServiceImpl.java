package com.example.stripe.service.impl;

import org.springframework.stereotype.Service;

import com.example.stripe.dto.CreatePaymentDTO;
import com.example.stripe.http.HttpServiceEngine;
import com.example.stripe.service.interfaces.PaymentService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService {
	
	private HttpServiceEngine httpServiceEngine;
	
	public PaymentServiceImpl(HttpServiceEngine httpServiceEngine){
		this.httpServiceEngine = httpServiceEngine;
	}

	@Override
	public String createPayment(CreatePaymentDTO createPaymentDTO) {
		log.info("Payment Invoked || CreatePaymentDTO:" +createPaymentDTO);
		
		httpServiceEngine.makeHttpCall();
		
		// TODO Auto-generated method stub
		return "Returned from PaymentServiceImpl";
	}

}
