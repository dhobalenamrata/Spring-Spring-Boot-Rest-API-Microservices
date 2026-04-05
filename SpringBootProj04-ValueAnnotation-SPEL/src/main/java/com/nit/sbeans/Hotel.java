package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;
import lombok.ToString;

@Component("hotel")
@Data
public class Hotel {
	
	@Autowired
	private MenuItemPrice mip;
	
	@Value("123") // Directly value injected
	private Integer hotelId;	
	@Value("${hotel.name}")
	private String hotelName;	
	@Value("${hotel.addr}")
	private String hotelAddr;	
	@Value("${hotel.contact}")
	private Long hotelMob;
	
	@Value("${customer.name}")
	private String custName;
	
	@Value("#{menuUp.idlyPrice+menuUp.dosaPrice}") // SPEL for Arithmetic Operation
	private Float billAmt;
	
	@Value("${os.name}") // os.name is fixed system property key
	private String osName;

	@Value("${user.name}") // user.name is fixed system property key
	private String windowName;
	
//	@Value("${path}") // Path is fixed env variable name
//	private String pathData;

	
}
