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
		
			//use service
			String msg = service.insertActor(vo);
			//return ResponseEntity object
			return new ResponseEntity<String>(msg, HttpStatus.CREATED);
		
	}//end of the method
	
	@PostMapping("/registerAll")
	public ResponseEntity<String> registerActorsInBatch(@RequestBody List<ActorVO> actorVO){
		
		//use service
		String msg = service.insertActorsBatch(actorVO);
		
		return new ResponseEntity<String>(msg, HttpStatus.CREATED);
		
	}
	
	@GetMapping("/all")
	public ResponseEntity<Iterable<ActorVO>> fetchAllActors(){
			
			//use service
			Iterable<ActorVO> allActors = service.showAllActors();
			
			return new ResponseEntity<Iterable<ActorVO>>(allActors, HttpStatus.OK);
		
	}//end of method
	
	@GetMapping("/find/{id}")
	public ResponseEntity<ActorVO> getActorById(@PathVariable int id){
			
			//use service
			ActorVO actorVO = service.showActorById(id);
			return new ResponseEntity<ActorVO>(actorVO, HttpStatus.OK);
		
	}//end of the method
	
	@GetMapping("/find/{start}/{end}")
	public ResponseEntity<Iterable<ActorVO>> fetchActorsByFeeRange(@PathVariable int start, @PathVariable int end){
			
			//use service
			Iterable<ActorVO> listVO= service.showActorByFeesRange(start, end);
			return new ResponseEntity<Iterable<ActorVO>>(listVO, HttpStatus.OK);
		
	}//end of the method
	
	@PutMapping("/update")
	public ResponseEntity<String> modifyActor(@RequestBody ActorVO vo){
		
			//use service			
			String msg = service.updateActor(vo);
			return new ResponseEntity<String>(msg, HttpStatus.OK);
		
	}//end of method
	
	@PatchMapping("/update/{id}/{hikePercentage}")
	public ResponseEntity<String> modifyActorFee(@PathVariable int id, @PathVariable double hikePercentage){
		
			//use service
			String msg = service.updateActorFeeById(id, hikePercentage);
			return new ResponseEntity<String>(msg, HttpStatus.OK);
		
	}//end of method
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> removeActorById(@PathVariable Integer id){
		
		String msg = service.deleteActorById(id);
		return new ResponseEntity<String>(msg, HttpStatus.OK);

	}
	
	@DeleteMapping("/delete/{start}/{end}")
	public ResponseEntity<String> deleteActorsByFeeRange(@PathVariable double start, @PathVariable double end){
	
		String msg = service.deleteActorsByFeeRange(start, end);
		return new ResponseEntity<String>(msg, HttpStatus.OK);
	
	}
}//end of the Class
