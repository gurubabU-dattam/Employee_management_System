package com.qsp.Employ_managementSystem.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.Employ_managementSystem.Entity.Employe;
import com.qsp.Employ_managementSystem.Repository.EmployeRepository;

@Repository
public class EmployeDao {

	@Autowired
	private EmployeRepository EmployeRepository;

	// save data
	public Employe EmployDao(Employe emp) {
		return EmployeRepository.save(emp);
	}

	// fetch data

	public List<Employe> EmployeList(Employe emp) {
		return EmployeRepository.findAll();
	}

	// find by the data into id

	public Employe getEmployeDaoByid(int id) {
		Optional<Employe> byId = EmployeRepository.findById(id);
		if (byId.isPresent()) {
			Employe employe = byId.get();
			return  employe;
		}

		return null;

	}
	
	//Deleted the record based on id
	
	public boolean deleteById(int id) {
		Optional<Employe> byId = EmployeRepository.findById(id);
		if(byId.isPresent()) {
			EmployeRepository.deleteById(id);  
			return true;
		}
		return false;
		
	}

}
