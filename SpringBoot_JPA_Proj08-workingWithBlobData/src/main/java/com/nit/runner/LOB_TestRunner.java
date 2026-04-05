package com.nit.runner;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.time.LocalDate;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.nit.entity.MarriageSeeker;
import com.nit.service.IMatrimonyServiceMgmt;

@Component
public class LOB_TestRunner implements CommandLineRunner {
	@Autowired
	private IMatrimonyServiceMgmt mSer;
	@Override
	public void run(String... args) throws Exception {
		Scanner sc = new Scanner(System.in);
//		System.out.print("Enter person name : ");
////		sc.nextLine();
//		String name = sc.nextLine();
//		System.out.println("name - "+name);
//		System.out.print("Enter person addr : ");
//		String addr = sc.nextLine();
//		System.out.println("addr - "+addr);
//		System.out.print("Enter person photo file complate path : ");
//		String photoPath = sc.nextLine().replace("?","");
////		sc.next();
//
//		System.out.println("photo - "+photoPath);
//		System.out.print("Enter person biodata file complate path : ");
//		String biodataPath = sc.nextLine().replace("?", "");
//		System.out.println("biodata - "+biodataPath);
//		System.out.print("Is person Indian ? ");
//		Boolean isIndian = sc.nextBoolean();
//		System.out.println("indian - "+isIndian);
//		// prepare byte[] for representing photo file content
//		InputStream is = new FileInputStream(photoPath);
//		byte[] photoData = new byte[is.available()];
//		photoData = is.readAllBytes();
//		
//		// prepare char[] for representing bio data file content
//		File file = new File(biodataPath);
//		Reader reader = new FileReader(file);
//		char[] bioDataContent = new char[(int)file.length()];
//		reader.read(bioDataContent);
//		
//		// preparing entity class object
//		MarriageSeeker ms = new MarriageSeeker(name, addr, photoData, 
//											  LocalDate.of(2001, 9, 17), 
//											  bioDataContent, isIndian);
//		
//		System.err.println(mSer.registerMarriageSeekier(ms));
//		System.out.println("*********************************************************");
		
		Optional<MarriageSeeker> opt = mSer.searchMarriageSeekerById(1L);
		if(opt.isPresent()) {
			MarriageSeeker seeker = opt.get();
			System.out.println(seeker.getId()+" "+seeker.getName()+" "+seeker.getAddr()+" "+seeker.getIsIndian());
			//////////////////////////////////////////////////////
			OutputStream os = new FileOutputStream("sd.jpg"); 
			os.write(seeker.getPhoto());
			os.flush();
			
			Writer writer = new FileWriter("sd.pdf");
			writer.write(seeker.getBiodata());
			writer.flush();
			
			os.close();
			writer.close();
			System.err.println("#LOBs retrived.....");
		} else {
			System.err.println("Record not found");
		}
		
	}

}
