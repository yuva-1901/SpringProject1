package com.example.demo;

public class OperatingSystem {
	
	String name ="Windows";
	String type ="Multi_tasking";
	public OperatingSystem() {
		super();
		// TODO Auto-generated constructor stub
	}
	public OperatingSystem(String name, String type) {
		super();
		this.name = name;
		this.type = type;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	
	
	
}
