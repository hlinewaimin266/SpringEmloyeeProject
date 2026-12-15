package com.examlpe.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User {
  private int id;
  private String email;
  private String password;
  private String role;
  public User()
  {
   }
 
  public User(int id, String email,String password,String role){

		this.id=id;
		this.email=email;
		this.password=password;
		this.role=role;
		
  }
}
	

