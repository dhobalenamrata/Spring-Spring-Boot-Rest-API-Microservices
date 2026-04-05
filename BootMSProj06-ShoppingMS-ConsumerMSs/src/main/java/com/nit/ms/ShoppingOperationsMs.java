package com.nit.ms;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.client.IBillingMsClientComp;

@RestController
@RequestMapping("/shopping-api")
@RefreshScope
public class ShoppingOperationsMs {
	
	@Autowired
	private IBillingMsClientComp client;
	
	@Value("${db.user}")
	private String username;
	@Value("${db.pwd}")
	private String password;	
	
	public ShoppingOperationsMs() {
		System.out.println("ShoppingOperationsMs :: 0-param constructor...");
	}


	@GetMapping("/purchase")
	public ResponseEntity<String> doShopping(){	
		System.out.println("Client component proxy class name :: "+client.getClass());
		System.out.println("Proxy class implementation interfaces :: "+Arrays.toString(client.getClass().getInterfaces()));
		System.out.println("Proxy class Methods :: "+Arrays.toString(client.getClass().getDeclaredMethods()));
		String msg = "Shirt, Trouser items are purchased..., db.user :: "+username+", db.password :: "+password;
		
		//invoke Target MS end point through client component
		ResponseEntity<String> resp = client.invokeDoBilling();
		
		//generate the final result
		String result = msg+" ... "+resp.getBody();
		
		//retrun ResponseEntity Object
		return new ResponseEntity<String>(result, HttpStatus.OK);
		
	}
}
