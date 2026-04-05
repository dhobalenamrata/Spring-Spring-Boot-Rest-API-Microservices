package com.nit.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.nit.entity.ActorEntity;
import com.nit.repository.IActorRepository;
import com.nit.vo.ActorVO;

@Service("actorService")	

public class ActorMgmtServiceImpl implements IActorMgmtService {
	@Autowired
	private IActorRepository repo;
	
	@Override
	public String insertActor(ActorVO actorVO) {
		
		// Convert ActorVO object to ActorEntity class object
		ActorEntity actorEntity = new ActorEntity();
		BeanUtils.copyProperties(actorVO, actorEntity);
		actorEntity.setCreatedBy(System.getProperty("user.name"));
		Integer aid = repo.save(actorEntity).getAid();
		
		return "Actor object is saved with id : "+aid;
	}

	@Override
	public String insertActorsBatch(Iterable<ActorVO> actorsVO) {
		//convert List<ActorVO> to List<ActorEntity> object
		List<ActorEntity> listActorEntities = new ArrayList<>();
		
		actorsVO.forEach(vo -> {
			ActorEntity entity = new ActorEntity();
			BeanUtils.copyProperties(vo, entity);
			entity.setCreatedBy(System.getProperty("user.name"));
			listActorEntities.add(entity);
		});
		
		//use saveAll Objects
		Iterable<ActorEntity> saveAll = repo.saveAll(listActorEntities);
		List<Integer> aids = StreamSupport.stream(saveAll.spliterator(), false).map(ActorEntity::getAid).collect(Collectors.toList());
		return aids.size()+" no. of records are saved having id values :: "+aids;
	}//end of the method

	@Override
	public Iterable<ActorVO> showAllActors() {
		
		Iterable<ActorEntity> listEntities = repo.findAll();
		List<ActorVO> listVO = new ArrayList<ActorVO>();
		//convert list of Entities to List<ActorVO>
		listEntities.forEach(entity->{
			ActorVO vo = new ActorVO();
			BeanUtils.copyProperties(entity, vo);
			listVO.add(vo);
		});
		
		return listVO;
	}//end of the method

	@Override
	public ActorVO showActorById(int id) {
		//Load the object
		ActorEntity entity = repo.findById(id).orElseThrow(()-> new IllegalArgumentException("Invalid Id..."));
		
		//Convert ActorEntity object to ActorVO object
		ActorVO vo = new ActorVO();
		BeanUtils.copyProperties(entity, vo);
		
		return vo;
	}

	@Override
	public Iterable<ActorVO> showActorByFeesRange(double startFee, double endFee) {
		//use repo
		Iterable<ActorEntity> listEntities = repo.findActorsByFeeRange(startFee, endFee);
		
		List<ActorVO> listVO= new ArrayList<>();
		//convert listEntities to listVO
		listEntities.forEach(entity ->{
			//convert each entity to each VO object
			ActorVO vo = new ActorVO();
			BeanUtils.copyProperties(entity, vo);
			listVO.add(vo);
		});		
		return listVO;
	}//end of the method

	@Override
	public String updateActor(ActorVO vo) {
		// use repo to load the object
		ActorEntity entity = repo.findById(vo.getAid()).orElseThrow(()->new IllegalArgumentException("Invalid Id..."));
		
		//Copy ActorVO object data to entity object
		BeanUtils.copyProperties(vo, entity);
		entity.setUdatedBy(System.getProperty("user.name"));
		
		//update the object
		repo.save(entity);
		return vo.getAid()+" Actor details are updated...";
	}//end of method

	@Override
	public String updateActorFeeById(int id, double hikePercentage) {
		//use repo to load object'
		ActorEntity entity = repo.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid Id..."));
		entity.setFee(entity.getFee()+(entity.getFee()*hikePercentage/100.0));
		
		//update the object
		repo.save(entity);
		return id+" actor Fee updated...";
	}//end of method

	@Override
	public String deleteActorById(int id) {
		//first find the object relevant to the id 
		ActorEntity entity = repo.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid Id...."));
		
		//delete the object
		repo.deleteById(id);
		return "Actor with id "+id+" deleted....";
	}

	@Override
	public String deleteActorsByFeeRange(double start, double end) {
		//use repo
		int count = repo.removeActorsByFeeRange(start, end);
		
		return count+" no. of actors are removed...";
	}

}//end of the Class
