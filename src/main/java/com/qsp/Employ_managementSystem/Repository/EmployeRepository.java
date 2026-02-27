package com.qsp.Employ_managementSystem.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qsp.Employ_managementSystem.Entity.Employe;

public interface EmployeRepository extends JpaRepository<Employe,Integer> {
	
	/**
	 * write a method user defined sorting
	 * 
	 * @param name
	 * @return
	 */

	List<Employe>findByNameContainingIgnoreCase(String name);
}
