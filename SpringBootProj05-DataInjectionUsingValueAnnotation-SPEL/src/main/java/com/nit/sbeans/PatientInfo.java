package com.nit.sbeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Component("pInfo")
@Setter
@Getter
@ToString
public class PatientInfo {
	@Value("101")
	private Integer pId;
	@Value("${pi.name}")
	private String name;
	@Value("${pi.mobNo}")
	private Long mobile;
	@Value("${pi.addr}")
	private String pAddr;
	
	@Value("#{dcc.xrayPrice+dcc.ctScanPrice+dcc.MRIPrice+dcc.ecgPrice}")
	private Double billAmt;

	@Value("#{dcc.ecgPrice<=0}") // SPEL
	private Boolean ecgFree;
	
	@Value("${os.name}") // Fixed system property name
	private String osName;
//	@Value("${path}") // Fixed env. variable name
//	private String pathData;
	
	@Autowired
	DiagnosticCenterCatalog dc;
	
	public PatientInfo() {
		super();
		System.out.println("PatientInfo.PatientInfo()");
	}
	
	
	
	
	
	
}
