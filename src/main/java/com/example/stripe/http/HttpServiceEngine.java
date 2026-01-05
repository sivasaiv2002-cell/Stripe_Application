package com.example.stripe.http;

import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class HttpServiceEngine {
	
	
	
	private RestClient restClient;
	
	public HttpServiceEngine(RestClient.Builder restClientBuilder) {
		this.restClient = restClientBuilder.build() ; 
	}
	
	public String makeHttpCall() {
		
		log.info("invoked makeHttpCall :"+ restClient);
		
		
		restClient.method(HttpMethod.POST);
	
		
		return "From HttpServiceEngine";
		
	}

}
