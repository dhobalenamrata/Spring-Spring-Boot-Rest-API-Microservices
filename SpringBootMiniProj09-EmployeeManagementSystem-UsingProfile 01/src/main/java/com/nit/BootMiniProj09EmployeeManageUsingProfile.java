package com.nit;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.controller.PayrollOperationsController;
import com.nit.model.Employee;

@SpringBootApplication
public class BootMiniProj09EmployeeManageUsingProfile{
	
	public BootMiniProj09EmployeeManageUsingProfile() {
		super();
		System.out.println("BootMiniProj09EmployeeManageUsingProfile.BootMiniProj09EmployeeManageUsingProfile()");
	}

	public static void main(String[] args) {
		System.out.println("BootMiniProj09EmployeeManageUsingProfile.main(start)");
		try (ConfigurableApplicationContext ctx = SpringApplication
				.run(BootMiniProj09EmployeeManageUsingProfile.class, args);
				Scanner sc = new Scanner(System.in)) {
//			System.err.println("******************************************************");
			PayrollOperationsController pRoll = ctx.getBean("payroll", PayrollOperationsController.class);
			int choice = 0;
			do {
				System.out.println("\t1. Add data");
				System.out.print("Enter your choice here : ");
				choice = sc.nextInt();
				switch (choice) {
				case 1:
					System.out.println("********************** Insert Employee Data *******************");
					System.out.print("Id : ");
					int id = sc.nextInt();
					System.out.print("Name : ");
					sc.nextLine();
					String name = sc.nextLine();
					System.out.print("Designation : ");
//					sc.nextLine();
					String des = sc.nextLine();
					System.out.print("Salary : ");
					Double sal = sc.nextDouble();
					System.out.print("Department No. : ");
					Integer depNo = sc.nextInt();
					Employee emp = new Employee();
					emp.setId(id);
					emp.setName(name);
					emp.setDesignation(des);
					emp.setSalary(sal);
					emp.setDeptNo(depNo);
					int res = pRoll.addData(emp);
					if (res == 1) {
						System.out.println("Employee data added successfully....");
					}
					break;
				default:
					System.out.println("Invalid choice.......");
				}
			} while (choice != 7);

			try {
				List<Employee> list = pRoll.showAllEmployeesByDesgs("JAVA DEVELOPER", "PHP DEVELOPER",
						"GRAPHIC DESIGNER");
				System.out.println("---------------------------------------------------");
				list.forEach(e -> {
					System.out.println(e);
				});

				System.out.println("---------------------------------------------------");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			System.out.println("BootMiniProj09EmployeeManageUsingProfile.main(end)");
		} // end of main try
		catch (Exception e) {
			System.out.println("Internal problem :: " + e.getMessage());
			e.printStackTrace();
		}

	}

}
