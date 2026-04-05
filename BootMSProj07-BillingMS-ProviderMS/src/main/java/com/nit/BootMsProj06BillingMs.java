package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class BootMsProj06BillingMs {

	public static void main(String[] args) {
		SpringApplication.run(BootMsProj06BillingMs.class, args);
	}

}
