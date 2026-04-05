package com.nit.service;

import java.util.Date;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class ReportGenerationService {
	
//	@Scheduled(initialDelay = 10000, fixedDelay = 3000)
//	public void showReprt() {
//		System.out.println("Report On :: "+new Date()+" | Thread name :: "+Thread.currentThread().getName());
//	}
//	
//	@Scheduled(initialDelay = 10000, fixedDelayString = "6000")
//	public void showReprt1() {
//		System.out.println("Report1 On :: "+new Date()+" | Thread name :: "+Thread.currentThread().getName());
//	}
//	
//	@Scheduled(initialDelay = 10000, fixedDelay = 9000)
//	public void showReprt2() {
//		System.out.println("Report2 On :: "+new Date()+" | Thread name :: "+Thread.currentThread().getName());
//	}
//	}
//	@Scheduled(cron = "20 * * * * *")
//	@Scheduled(cron = "0 55 * * * *")
//	@Scheduled(cron = "0 0 10 1 * *")
//	@Scheduled(cron = "0 0 10 15 8 *")
//	@Scheduled(cron = "0 30 7 20 10 *")
//	@Scheduled(cron = "0 0 9,12 * * *")
//	@Scheduled(cron = "0 12 9-12 * * *")
//	@Scheduled(cron = "0 0 10 1 1 0")
//	@Scheduled(cron = "0 0 17 * * THU-SAT")
//	@Scheduled(cron = "0 * 18 * * *")
//	@Scheduled(cron = "0 0 10 ? * TUE") // NOTE : ? can be use only at the position day(of month) & week day 
//	public void showReport() {
//		System.out.println("Report generated on :: "+new Date());	
//	}
	
//	@Scheduled(cron = "0/10 * * * * *") 
//	@Scheduled(cron = "0 0/2 10 * * *")
//	@Scheduled(cron = "0 0 10 1/3 * *")
//	@Scheduled(cron = "0 0 10 29 2 *")
//	@Scheduled(cron = "0/30 1/20 * * * *")
//	@Scheduled(cron = "4/5 9/10 10 * * *")
//	@Scheduled(cron = "0 0 19 ? 1/3 ?")	// in this example we can use ? or *
//	@Scheduled(cron = "@hourly")
	@Scheduled(cron = "0 49 8 * * FRI#2")	
	public void showReport() {
		System.out.println("Report generated on :: "+new Date());	
	}
}
