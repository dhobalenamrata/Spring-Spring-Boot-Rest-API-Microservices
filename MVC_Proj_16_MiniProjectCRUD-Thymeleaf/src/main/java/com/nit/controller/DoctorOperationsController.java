package com.nit.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.nit.entity.Doctor;
import com.nit.service.IDoctorMgmtService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/doctor-api")
public class DoctorOperationsController {
	@Autowired
	private IDoctorMgmtService docService;
	public DoctorOperationsController(){
		System.err.println("DoctorOperationsController.DoctorOperationsController()");
	}
	@GetMapping("/home")
	public String showHomePage() {
		System.err.println("DoctorOperationsController.showHomePage()");
		return "welcome";
	}
	@GetMapping("report") // [G]
	public String showReport(Map<String, Object> map) {
		System.err.println("DoctorOperationsController.showReport()");
		
		// use Service
		List<Doctor> listOfAllDoctors = docService.showAllDoctors();
		
		// keeping result in modelAttribute
		map.put("allDoctors", listOfAllDoctors);
		
		// returning LVN
		return "show_report";
	}
	@GetMapping("/register")
	public String showFormPageForRegisterDoctor(@ModelAttribute("doctor") Doctor doctor) {
		System.err.println("DoctorOperationsController.showFormPageForRegisterDoctor()");
		// return LVN
		return "doctor_register_form";
	}
	/*
	@PostMapping("/register") // here double posting problem 
	public String registerDoctor(@ModelAttribute("doctor") Doctor doctor, 
												Map<String, Object> map) {
		
		System.out.println("DoctorOperationsController.registerDoctor()");
		// use Service obj
		String msg = docService.registerDoctor(doctor);
		
		List<Doctor> list = docService.showAllDoctors(); // rewriting the same logic in this method
		
		// keeping result msg in model attribute
		map.put("resultMsg", msg);
		map.put("allDoctors", list);
		// returning LVN
		return "show_report";
	} */
	
	/*
									// PRG - Post Redirect Get
	@PostMapping("/register") // here Solution-1(PRG pattern)[P] of double posting problem 
	public String registerDoctor(@ModelAttribute("doctor") Doctor doctor, 
												Map<String, Object> map) {
		
		System.err.println("DoctorOperationsController.registerDoctor()");
		
		// use Service obj
		String msg = docService.registerDoctor(doctor);
		
		// keeping result msg in model attribute
		map.put("resultMsg", msg);

		// returning LVN
		return "redirect:report"; // [R]
//		Problem in this Solution - We are not getting success msg, because here both methods are using different request mode

//		return "forward:report"; // [R] - Not Allowed > because forward:report current method mode is with Post method & the to whom we are trying to redirect is Get method mode 
//		NOTE :- forward:report Says the current method mode  & The target method mode must be same type of method mode Get-Get || Post-Post
//		NOTE :- redirect:report Says the current method mode & The target method mode must be same type of method mode Get-Get || Post-Post

	} */
	
	/*									(BEST)
	@PostMapping("/register") // here Solution-2(PRG pattern)[P] of double posting problem 
	public String registerDoctor(@ModelAttribute("doctor") Doctor doctor, 
												RedirectAttributes attr) {
		
		System.out.println("DoctorOperationsController.registerDoctor()");
		// use Service obj
		String msg = docService.registerDoctor(doctor);
		
		// keeping result msg in model attribute
		attr.addFlashAttribute("resultMsg", msg);
		
		// redirecting request
		return "redirect:report"; 
	} */
	

	@PostMapping("/register") // here Solution-3(Session)[P] of double posting problem 
	public String registerDoctor(@ModelAttribute("doctor") Doctor doctor, 
												HttpSession ses) {
		
		System.out.println("DoctorOperationsController.registerDoctor()");
		// use Service obj
		String msg = docService.registerDoctor(doctor);
		
		// keeping result msg in model attribute
		ses.setAttribute("resultMsg", msg);
		
		// redirecting request
		return "redirect:report"; 
	}
	
	@GetMapping("/edit")		
	public String editDoctorFormPage(@ModelAttribute("doctor") Doctor doctor,
													@RequestParam("no") int id) {
		// use Service
		Doctor doc = docService.fetchDoctorById(id);
		
		// copy doc object data to doctor(ModelAttribute) object
		BeanUtils.copyProperties(doc, doctor);
		
		return "doctor_edit_form";
	}
	
	@PostMapping("/edit")
	public String editDoctor(@ModelAttribute("doctor") Doctor doctor,
							RedirectAttributes attr) {
		System.err.println("DoctorOperationsController.editDoctor()");
		doctor.setUpdatedBy(System.getProperty("user.name"));
		// use service
		String msg = docService.editDoctor(doctor);
		
		// keep result in flash attribute
		attr.addFlashAttribute("resultMsg", msg);
		return "redirect:report";
	}
	@GetMapping("/delete")
	public String removeDoctorById(@RequestParam("no") int id,
								 Map<String, Object> map) {
		// use service obj
		String msg = docService.deleteDoctorById(id);
		
		// keep the result in flash Attribute
		map.put("resultMsg", msg);
		
		// redirecting
		return "forward:report";
		
	}
}
