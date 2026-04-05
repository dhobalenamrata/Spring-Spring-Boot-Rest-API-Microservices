package com.nit;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.nit.controller.HospitalController;
import com.nit.model.Hospital;

@SpringBootApplication
public class SpringBootAssignment03MiniProjHospitalManagementSystemApplication {

	public static void main(String[] args) {
		System.out.println("SpringBootAssignment03MiniProjHospitalManagementSystemApplication.main(start)");
		
		try(ConfigurableApplicationContext ctx = 
				SpringApplication.run(SpringBootAssignment03MiniProjHospitalManagementSystemApplication.class, args);
				Scanner sc = new Scanner(System.in))
		{
			HospitalController control = ctx.getBean("control", HospitalController.class);
			int choice = 0;
			do {
				long code = 0;
				String name = null;
				System.out.println("\t1. add a new Hospital");
				System.out.println("\t2. Show all hospitals list");
				System.out.println("\t3. Show 1 hospital by code");
				System.out.println("\t4. Show 1 hospital by Name");
				System.out.println("\t5. Update hospital by code");
				System.out.println("\t6. Delete hospital by code");
				System.out.println("\t7. Exit");
				System.out.print("Enter your choice here : ");
				choice = sc.nextInt();
				switch(choice) {
				case 1:
					System.out.println("****************** Provide Hospital Datails here ***************");
					System.out.print("Hospital Code : ");
					code = sc.nextInt();
					System.out.print("Hospital Name : ");
					sc.nextLine();
					name = sc.nextLine();
					System.out.print("Hospital Address : ");
					String addr = sc.nextLine();
					System.out.print("Hospital Contact No. : ");
					long mob = sc.nextLong();
					System.out.print("Hospital Email : ");
					String mail = sc.nextLine();
					sc.nextLine();
					System.out.print("Hospital Specialization : ");
					String spe = sc.nextLine();
					Hospital obj = new Hospital(code, name, addr, mob, mail, spe);
					int res = control.addHospitalData(obj);
					if(res==1) {
						System.out.println("Hospital details added successfully....");
					}else {
						System.err.println("Adding hospital details failed....");
					}
					break;
				case 7:
					choice = 7;
					System.out.println("exiting from the application.....");
					break;
					default : 
						System.out.println("Invalid choice !!!!!!");
					
				}
				
			} while(choice!=7);
			
		} catch(Exception e) {
			System.out.println("The Problem : "+e.getMessage());
			e.printStackTrace();
		}
		
		System.out.println("SpringBootAssignment03MiniProjHospitalManagementSystemApplication.main(end)");

		
		
	}

}
