package com.nit.service;

public interface IOToMAssoiciationMgmtService {
	public void saveDataUsingParent();
	public void saveDataUsingChild();
	public void loadDataUsingParent();
	public String deleteByPersonId(Integer pId);
	public void addNewChildToAParentById(Integer pId);
}
