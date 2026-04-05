package com.nit;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.controller.PayrollOperationsController;
import com.nit.model.Employee;

@SpringBootApplication
public class SpringBootMiniProj04EmployeeManagementSystemApplication {

	public static void main(String[] args) {
		System.out.println("SpringBootMiniProj04EmployeeManagementSystemApplication.main(start)");
		try(ConfigurableApplicationContext ctx = 
				SpringApplication.run(SpringBootMiniProj04EmployeeManagementSystemApplication.class, args);
			Scanner sc = new Scanner(System.in)	
			)
		{	
			PayrollOperationsController pRoll = ctx.getBean("payroll", PayrollOperationsController.class);
			
			try {
				List<Employee> list = pRoll.showAllEmployeesByDesgs("JAVA DEVELOPER", "PHP DEVELOPER", "GRAPHIC DESIGNER");
				System.out.println("---------------------------------------------------");
				list.forEach(e -> {
					System.out.println(e);
				});
				
				System.out.println("---------------------------------------------------");
			
			} catch (Exception e) {
				e.printStackTrace();
			}			
		}// end of main try
		catch(Exception e) {
			System.out.println("Internal problem :: "+e.getMessage());
			e.printStackTrace();
		}
		
	}

}
