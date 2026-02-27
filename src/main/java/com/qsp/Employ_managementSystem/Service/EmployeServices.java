package com.qsp.Employ_managementSystem.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.qsp.Employ_managementSystem.CoustemExpection.EmpidValadataionExpection;
import com.qsp.Employ_managementSystem.Dao.EmployeDao;
import com.qsp.Employ_managementSystem.Entity.Employe;
import com.qsp.Employ_managementSystem.Repository.EmployeRepository;

@Service
public class EmployeServices {

	@Autowired
	private EmployeDao dao;
	
	@Autowired
	private EmployeRepository employeRepository;
	
	//save the data in the data base
	public Employe saveDao(Employe emp) {
		
		if(emp.getName()!=null) {
		return dao.EmployDao(emp);
		}
		else {
			throw new NullPointerException();
		}
	}
	
	//get all data
	
	public List<Employe>getEmployeData(Employe emp){
		return dao.EmployeList(emp);
	}
	
	//find the data based on id
	
	public Employe fechdatabasedonidDao(int id) {
		if(id>=1) {
			Employe employeDaoByid = dao.getEmployeDaoByid(id);
			if(employeDaoByid!=null) {
				return employeDaoByid;
			}
			return null;
		}
		else {
			throw new EmpidValadataionExpection("emp id cant negtive");
		}
	}
	
	//update the employee data based on the id
	public Employe updateEmployee(int id, Employe emp) {

	    Employe existing = dao.getEmployeDaoByid(id);

	    if (existing != null) {
	        if (emp.getName() != null)
	            existing.setName(emp.getName());

	        if (emp.getSalary() != null)
	            existing.setSalary(emp.getSalary());

	        if (emp.getEmail() != null)
	            existing.setEmail(emp.getEmail());

	        return dao.EmployDao(existing);
	    }

	    return null;
	}

	
		//write the method to user defined sorting
		
		public List<Employe> findByName(String name){
			return employeRepository.findByNameContainingIgnoreCase(name);
	}
		
		//delete the method using user id
		public String deleateByIdSrevice(int id) {
			  boolean deleteById = dao.deleteById(id);
			  if(deleteById) {
				  return "data is deleated";
			  }
			  return "data is notfound";
}
}