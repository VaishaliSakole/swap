package com.tka.augast22;

import java.io.Serializable;

public class student implements Serializable {
	private String name;
	private String email;
	private transient String password;
	public student(String name, String email, String password) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	@Override
	public String toString() {
		return "student [name=" + name + ", email=" + email + ", password=" + password + "]";
	}
}
