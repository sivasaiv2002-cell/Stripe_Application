package com.example.stripe.service.impl;

import org.springframework.stereotype.Service;

import com.example.stripe.dto.CreatePaymentDTO;
import com.example.stripe.service.interfaces.PaymentService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService {

	@Override
	public String createPayment(CreatePaymentDTO createPaymentDTO) {
		log.info("Payment Invoked || CreatePaymentDTO:" +createPaymentDTO);
		
		// TODO Auto-generated method stub
		return "Returned from PaymentServiceImpl";
	}

}
