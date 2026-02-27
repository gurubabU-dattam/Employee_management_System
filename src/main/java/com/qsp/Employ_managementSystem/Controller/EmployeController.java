package com.qsp.Employ_managementSystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.qsp.Employ_managementSystem.Entity.Employe;
import com.qsp.Employ_managementSystem.ResponsStature.ResponceStature;
import com.qsp.Employ_managementSystem.Service.EmployeServices;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/Employe")
@CrossOrigin(origins = "*")
public class EmployeController {

	@Autowired
	private EmployeServices employeServices;

	@PostMapping
	public ResponseEntity<ResponceStature<Employe>> saveData(@RequestBody Employe emp) {
		ResponceStature<Employe> employe = new ResponceStature<Employe>();
		employe.setStatuscode(HttpStatus.CREATED.value());

		// employe.setStatusCode(201);
		employe.setMsg("employe data is saved sucessfulliy");
		Employe e = employeServices.saveDao(emp);
		employe.setData(e);

		return new ResponseEntity<ResponceStature<Employe>>(employe, HttpStatus.CREATED);
	}

	@GetMapping
	public List<Employe> getEmployeData(Employe emp) {
		return employeServices.getEmployeData(emp);
	}

//	fetch based on id
	@GetMapping("/{id}")
	public ResponseEntity<ResponceStature<Employe>> fechdatabyid(@PathVariable int id) {
		Employe fechdatabasedonidDao = employeServices. fechdatabasedonidDao(id);
		if (fechdatabasedonidDao != null) {
			ResponceStature<Employe> rs = new ResponceStature<Employe>();
			rs.setStatuscode(HttpStatus.ACCEPTED.value());
			rs.setMsg("Employe data is sucessfully retriew");
			rs.setData(fechdatabasedonidDao);
			return new ResponseEntity<ResponceStature<Employe>>(rs, HttpStatus.ACCEPTED);
		}else {
			ResponceStature<Employe> rs = new ResponceStature<Employe>();
			rs.setStatuscode(HttpStatus.NOT_FOUND.value());
			rs.setMsg("Employe data is sucessfully retriew");
			rs.setData(fechdatabasedonidDao);
			return new ResponseEntity<ResponceStature<Employe>>(rs, HttpStatus.NOT_FOUND);
			
		}

	}
	
	//Design the end point update
	@PutMapping("/{id}")
	public ResponseEntity<ResponceStature<Employe>> updateEmployee(
	        @PathVariable int id,
	        @RequestBody Employe emp) {

	    Employe updatedEmp = employeServices.updateEmployee(id, emp);

	    ResponceStature<Employe> rs = new ResponceStature<>();

	    if (updatedEmp != null) {
	        rs.setStatuscode(HttpStatus.OK.value());
	        rs.setMsg("Employee updated successfully");
	        rs.setData(updatedEmp);

	        return new ResponseEntity<>(rs, HttpStatus.OK);
	    } else {
	        rs.setStatuscode(HttpStatus.NOT_FOUND.value());
	        rs.setMsg("Employee not found with id: " + id);
	        rs.setData(null);

	        return new ResponseEntity<>(rs, HttpStatus.NOT_FOUND);
	    }
	}
	@GetMapping("/search/name")
	public List<Employe> getnamedata(@RequestParam String name) {
		return employeServices.findByName(name);
	}
	
	//Delete by id 
	@DeleteMapping("/{id}")
	public String deleteDataBasdOnId(@PathVariable int id) {
		return employeServices.deleateByIdSrevice(id);
}
}