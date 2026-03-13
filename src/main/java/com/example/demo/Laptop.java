package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class Laptop { 
	int cost = 47999;
	String name = "Vivo";

 public Laptop() {
	super();
	// TODO Auto-generated constructor stub
 }
 public Laptop(int cost, String name) {
		super();
		this.cost = cost;
		this.name = name;
	}
 public double getCost() {
	return cost;
 }
 public void setCost(int cost) {
	this.cost = cost;
 }
 public String getName() {
	return name;
 }
 public void setName(String name) {
	this.name = name;
 }
}
