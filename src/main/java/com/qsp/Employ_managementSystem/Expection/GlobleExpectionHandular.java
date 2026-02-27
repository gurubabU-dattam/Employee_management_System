package com.qsp.Employ_managementSystem.Expection;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.qsp.Employ_managementSystem.CoustemExpection.EmpidValadataionExpection;
import com.qsp.Employ_managementSystem.ResponsStature.ResponceStature;

@RestControllerAdvice
public class GlobleExpectionHandular {
	/**
	 * this method is responcible to handel null pointer expection
	 * 
	 * @return
	 */

	@ExceptionHandler(NullPointerException.class)
	public ResponseEntity<ResponceStature<String>> nullpointerExpection() {
		ResponceStature<String> responceStature = new ResponceStature<String>();
		responceStature.setStatuscode(HttpStatus.BAD_REQUEST.value());
		responceStature.setMsg("name cant be null");
		responceStature.setData(null);

		return new ResponseEntity<ResponceStature<String>>(responceStature, HttpStatus.BAD_REQUEST);

	}
	
	@ExceptionHandler(EmpidValadataionExpection.class)
	public ResponseEntity<ResponceStature<String>> empidValadataionExpection() {
		ResponceStature<String> responceStature = new ResponceStature<String>();
		responceStature.setStatuscode(HttpStatus.BAD_REQUEST.value());
		responceStature.setMsg("empid cant be negtive");
		responceStature.setData(null);

		return new ResponseEntity<ResponceStature<String>>(responceStature, HttpStatus.BAD_REQUEST);

	}

}
