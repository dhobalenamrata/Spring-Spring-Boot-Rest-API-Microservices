package com.nit.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.service.IActorMgmtService;
import com.nit.vo.ActorVO;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("actor-api")
public class ActorOperationsController {
	
	@Autowired
	private IActorMgmtService service;
	
	@PostMapping("/register")
	public ResponseEntity<String> registerActor(@RequestBody ActorVO vo){
		try {
			//use service
			String msg = service.insertActor(vo);
			//return ResponseEntity object
			return new ResponseEntity<String>(msg, HttpStatus.CREATED);
			
		}catch(Exception e) {
			return new ResponseEntity<String>("Some problem in registration : "+e.getMessage(), 
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}//end of the method
	
	@PostMapping("/registerAll")
	public ResponseEntity<String> registerActorsInBatch(@RequestBody List<ActorVO> actorVO){
		try {
		//use service
		String msg = service.insertActorsBatch(actorVO);
		
		return new ResponseEntity<String>(msg, HttpStatus.CREATED);
	
		}catch(Exception e) {
		
			return new ResponseEntity<String>("Problem in registration :: "+e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}	
	}
	
	@GetMapping("/all")
	public ResponseEntity<?> fetchAllActors(){
		try {
			//use service
			Iterable<ActorVO> allActors = service.showAllActors();
			
			return new ResponseEntity<Iterable<ActorVO>>(allActors, HttpStatus.OK);
		} catch(Exception e) {
			e.printStackTrace();
			return new ResponseEntity<String>("Problem in Retriving :: "+e.getMessage(), HttpStatus.OK);
		}
	}//end of method
	
	@GetMapping("/find/{id}")
	public ResponseEntity<?> getActorById(@PathVariable int id){
		try {
			//use service
			ActorVO actorVO = service.showActorById(id);
			return new ResponseEntity<ActorVO>(actorVO, HttpStatus.OK);
		
		} catch(Exception e) {
			
			return new ResponseEntity<String>("Problem in retriving object :: "+e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
			
		}
	}//end of the method
	
	@GetMapping("/find/{start}/{end}")
	public ResponseEntity<?> fetchActorsByFeeRange(@PathVariable int start, @PathVariable int end){
		try {
			//use service
			Iterable<ActorVO> listVO= service.showActorByFeesRange(start, end);
			return new ResponseEntity<Iterable<ActorVO>>(listVO, HttpStatus.OK);
		} catch(Exception e) {
			e.printStackTrace();
			return new ResponseEntity<String>("Problem in retriving object :: "+e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}//end of the method
	
	@PutMapping("/update")
	public ResponseEntity<String> modifyActor(@RequestBody ActorVO vo){
		try {
			//use service
			
			String msg = service.updateActor(vo);
			return new ResponseEntity<String>(msg, HttpStatus.OK);
		} catch(Exception e) {
			return new ResponseEntity<String>("Problem in updation : "+e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}//end of method
	
	@PatchMapping("/update/{id}/{hikePercentage}")
	public ResponseEntity<String> modifyActorFee(@PathVariable int id, @PathVariable double hikePercentage){
		try {
			//use service
			String msg = service.updateActorFeeById(id, hikePercentage);
			return new ResponseEntity<String>(msg, HttpStatus.OK);
		} catch(Exception e) {
			return new ResponseEntity<String>("Problem in updation : "+e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}//end of method
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> removeActorById(@PathVariable Integer id){
		try {
		
		String msg = service.deleteActorById(id);
		return new ResponseEntity<String>(msg, HttpStatus.OK);

		} catch(Exception e) {
			e.printStackTrace();
			return new ResponseEntity<String>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);

		}
	}
	
	@DeleteMapping("/delete/{start}/{end}")
	public ResponseEntity<String> deleteActorsByFeeRange(@PathVariable double start, @PathVariable double end){
	try {
		String msg = service.deleteActorsByFeeRange(start, end);
		return new ResponseEntity<String>(msg, HttpStatus.OK);
	}catch (Exception e) {
		// TODO: handle exception
		e.printStackTrace();
		return new ResponseEntity<String>("Problem in deletion : "+e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
	}	
	}
}//end of the Clas
