package com.example.stripe.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.stripe.dto.CreatePaymentDTO;
import com.example.stripe.pojo.CreatePaymentReq;
import com.example.stripe.service.interfaces.PaymentService;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/v1/payments")
@Slf4j
public class PaymentController {
	
	private PaymentService paymentService;
	
	
	private ModelMapper modelMapper;
	

	
	
	
	
	public PaymentController(PaymentService paymentService, ModelMapper modelMapper) {
		this.paymentService = paymentService;
		this.modelMapper = modelMapper;
	}
	
	
		@PostMapping
		public ResponseEntity<String> createPayment(@RequestBody  CreatePaymentReq createPaymentReq) {
			
			log.info("Payment Invoked || CreatePaymentReq:" + createPaymentReq);
			
			
			CreatePaymentDTO paymentDTO = modelMapper.map(createPaymentReq, CreatePaymentDTO.class);
			
			log.info("Converted to DTO PaymentDTO:" + paymentDTO);
		
			String response = paymentService.createPayment(paymentDTO); 
			
			return new ResponseEntity<>("Payment created successfully " +response, HttpStatus.CREATED);
		}
	
		
		@GetMapping("/{id}")
		public String getPayment(@PathVariable String id) {
			
			log.info("Payment Reflected id:" + id);
			
			return "Payment Reflected successfully: " +id;
		}
		
		
		@PostMapping("/{id}")
		public String expirePayment(@PathVariable String id) {
			
			log.info("Payment Expired id:" + id);
			
			return "Payment Expired Successfully";
		}
		
		
		
		
		
		
		
	
}