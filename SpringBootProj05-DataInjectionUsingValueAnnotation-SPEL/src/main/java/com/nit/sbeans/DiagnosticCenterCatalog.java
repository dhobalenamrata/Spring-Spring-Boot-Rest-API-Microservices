package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Component("dcc")
@Setter
@Getter
public class DiagnosticCenterCatalog {
	@Value("${dc.xrayRate}")
	private Double xrayPrice;
	@Value("${dc.ctScanRate}")
	private Double ctScanPrice;
	@Value("${dc.mriScanRate}")
	private Double MRIPrice;
	@Value("${dc.ecgRate}")
	private Double ecgPrice;
	
	public DiagnosticCenterCatalog() {
		super();
		System.out.println("DiagnosticCenterCatalog.DiagnosticCenterCatalog()");
		
	}
	
}
