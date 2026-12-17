package com.examlpe.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Department {

	private int id;
	private String name;
	private String description;
	private int departmentId;
	 public Department() {
	
}
	
public Department(int id, String name,String description) {

	this.id=id;
	this.name=name;
	this.description=description;

}
}
