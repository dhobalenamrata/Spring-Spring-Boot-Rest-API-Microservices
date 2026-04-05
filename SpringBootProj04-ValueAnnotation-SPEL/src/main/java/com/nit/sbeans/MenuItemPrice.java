package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component("menuUp")
@Data
public class MenuItemPrice {
	public MenuItemPrice() {
		super();
		System.err.println("MenuItemPrice.MenuItemPrice()");
	}
	@Value("${menu.dosaRate}")
	private Float dosaPrice;
	@Value("${menu.idlyRate}")
	private Float idlyPrice;
	@Value("${menu.pohaRate}")
	private Float pohaPrice;
	@Value("${menu.vpRate}")
	private Float vpPrice;
	
	public void print()
	{
		System.out.println("MenuItemPrice.print()");
	}
	
	
}
