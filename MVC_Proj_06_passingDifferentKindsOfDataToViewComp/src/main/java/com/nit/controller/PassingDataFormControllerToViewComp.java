package com.nit.controller;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.nit.bean.Employee;

@Controller
public class PassingDataFormControllerToViewComp {
	@RequestMapping("/")
	public String showWelcomePage() {
		return "welcome";
	}
	//passing simple values
	@RequestMapping("showSimpleData")
	public String showSimpleData(Map<String, Object> map){
		map.put("intVal", 101);
		map.put("strVal", "strData");
		map.put("fltVal", 10.5f);
		return "simpleData";
	}
	// passing entity cls object
	@RequestMapping("empData")
	public String showEmpData(Map<String, Object> map){ // showing model cls obj
		Employee e = new Employee();
		e.setEId(101);
		e.setName("Namu");
		e.setSalary(35000D);
		map.put("emp", e);
		return "showEmpData";
	}
	//passing collection object
	@RequestMapping("showCollectionObj")
	public String showCollectionObj(Map<String, Object> map) {
		List<Employee> list = List.of(new Employee(101, "Namu", 45000D),
									new Employee(102, "Shubham", 75000D),
									new Employee(103, "Shraddha", 75000D));
		map.put("myList", list);
		return "showCollection";
	}
}
