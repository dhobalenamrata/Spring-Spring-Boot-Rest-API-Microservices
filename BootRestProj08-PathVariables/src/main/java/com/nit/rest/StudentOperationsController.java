package com.nit.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student-api")
public class StudentOperationsController {
//                       Path Variable names
//	@GetMapping("/report/{sno}/{sname}/{sadd}")
//	public ResponseEntity<String> showStudentData(
//			@PathVariable("sno") String no,
//			@PathVariable("sname") String name,
//			@PathVariable String sadd
//			){
//		
//		System.out.println("Path Variable recieved data : "+no+", "+name+", "+sadd);
//	
//		return new ResponseEntity<String>("Path variable values : "+no+" ... "+name+" ... "+sadd, HttpStatus.OK);
//	}
	
//	@GetMapping(value={"/report/{sno}/{sname}/{sadd}","/report/{sno}/{sname}", "/report/{sno}","/report"})
//	public ResponseEntity<String> showStudentData(
//			@PathVariable(name="sno", required=false) String no,
//			@PathVariable(name="sname", required=false) String name,
//			@PathVariable(required=false) String sadd
//			){
//		
//		System.out.println("Path Variable recieved data : "+no+", "+name+", "+sadd);
//	
//		return new ResponseEntity<String>("Path variable values : "+no+" ... "+name+" ... "+sadd, HttpStatus.OK);
//	}
	
	////////////////////////////////////////////////////////////////////////////////
	
	@GetMapping("/report/no/name")
	public ResponseEntity<String> fetchData1(
			@PathVariable(name="no", required=false) Integer sno,
			@PathVariable(name="name", required = false) String sname
		){
		
		return new ResponseEntity<String>("fetchData1", HttpStatus.OK);
	}
	
	@GetMapping("/report/no/{name}")
	public ResponseEntity<String> fetchData2(
			@PathVariable(name="no", required=false) Integer sno,
			@PathVariable(name="name", required = false)  String sname
			){
		
		return new ResponseEntity<String>("fetchData2", HttpStatus.OK);
	}
	
	@GetMapping("/report/{no}/name")
	public ResponseEntity<String> fetchData3(
			@PathVariable(name="no", required=false) Integer sno,
			@PathVariable(name="name", required = false) String sname
			){
		
		return new ResponseEntity<String>("fetchData3", HttpStatus.OK);
	}	
	
	@GetMapping("/report/{no}/{name}")
	public ResponseEntity<String> fetchData4(
			@PathVariable(name="no", required=false) Integer sno,
			@PathVariable(name="name", required = false) String sname
			){
		
		return new ResponseEntity<String>("fetchData4", HttpStatus.OK);
	}
	
}
