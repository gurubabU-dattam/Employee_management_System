package com.qsp.Employ_managementSystem.ResponsStature;

public class ResponceStature<T>{
private Integer statuscode;
private String msg;
private T data;


public Integer getStatuscode() {
	return statuscode;
}
public void setStatuscode(Integer statuscode) {
	this.statuscode = statuscode;
}
public String getMsg() {
	return msg;
}
public void setMsg(String msg) {
	this.msg = msg;
}
public T getData() {
	return data;
}
public void setData(T data) {
	this.data = data;
}
}
