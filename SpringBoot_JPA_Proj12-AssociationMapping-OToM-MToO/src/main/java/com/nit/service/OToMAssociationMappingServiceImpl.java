package com.nit.service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nit.entity.Person;
import com.nit.entity.PhoneNumber;
import com.nit.repository.IPersonRepository;
import com.nit.repository.IPhoneNumberRepository;

@Service("OToMService")
public class OToMAssociationMappingServiceImpl implements IOToMAssoiciationMgmtService {
	@Autowired
	private IPersonRepository perRepo;
	@Autowired
	private IPhoneNumberRepository phnoRepo;
	
	@Override
	public void saveDataUsingParent() {
		// Create parent object
		Person per = new Person("Raje", "hyd");
		
		// Create Child objects
		PhoneNumber pn1 = new PhoneNumber(1111111L, "airtel", "personal");
		PhoneNumber pn2 = new PhoneNumber(2222222L, "vi", "office");
		//            ->
		// ADD PARENT TO CHILD
		pn1.setPersonInfo(per); pn2.setPersonInfo(per);
		
		//	          ->
		// ADD CHILDS TO PARENT
		Set<PhoneNumber> phoneSet = new HashSet();
		phoneSet.add(pn1);
		phoneSet.add(pn2);
		per.setContactDetails(phoneSet);
		
		// SAVE THE PARENT OBJECT 
		perRepo.save(per);
		System.out.println("Person & his associated phoneNumbers are saved(Parent to Child)");
	}// method end

	@Override
	public void saveDataUsingChild() {
		// create parent object
		Person per = new Person("ramesh", "vizag");

		// create child object
		PhoneNumber pn1 = new PhoneNumber(333333333L, "airtal", "personal");
		PhoneNumber pn2 = new PhoneNumber(444444444L, "vi", "office");
		
		// ADD PARENT TO CHILD
		pn1.setPersonInfo(per);
		pn2.setPersonInfo(per);
		
		// ADD CHILDs TO PARENT
		Set<PhoneNumber> phonesSet = new HashSet();
		phonesSet.add(pn1);
		phonesSet.add(pn2);
		per.setContactDetails(phonesSet);
		
		// SAVE THE PARENT OBJECTs;
		phnoRepo.save(pn1);
		phnoRepo.save(pn2);
		System.out.println("Person & his associated phoneNumbers are saved(Child to Parent)");
		
	}

	@Override
	public void loadDataUsingParent() {
		Iterable<Person> itr = perRepo.findAll();
		itr.forEach(per -> {
			System.out.println("Person :: "+per);
			
			// get childs of each parent
			Set<PhoneNumber> childs = per.getContactDetails();
			System.out.println("Childs count :: "+childs.size());
			childs.forEach(phn ->{
				System.out.println("Child :: "+phn.getMob());
			});
			System.out.println("...................................");
		});
		
	}

	@Override
	public String deleteByPersonId(Integer pId) {
		Optional<Person> opt = perRepo.findById(pId);
		if(opt.isPresent()) {
			perRepo.delete(opt.get());
			return "Person with Id : "+pId+" & his phoneNumber details deleted...";
		}
		return "Person with id : "+pId+" not found...";
	}

	@Override
	public void addNewChildToAParentById(Integer pId) {
		Optional<Person> opt = perRepo.findById(pId);
		if(opt.isPresent()) {
			// getting existing Person(Parent obj) 
			Person per = opt.get();
			// getting set/list of childs of the parent obj
			Set<PhoneNumber> setOfChildObjs = per.getContactDetails();
			// creating a new child obj to add to the existing parent obj
			PhoneNumber ph = new PhoneNumber(141414141414L, "airtel", "office");
			// 
			ph.setPersonInfo(per);
			setOfChildObjs.add(ph);
		}
	}

}
