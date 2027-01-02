package com.learning.entity;

import java.util.List;
import java.util.Map;
import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
//
//@Data
//@AllArgsConstructor
//@NoArgsConstructor

public class Employee {

	
	private int id;
	private String name,gender;
	private Address address;
	//ye dependencies hmne ddal di abb isse inject krna h
	private List<Integer> list;
	private Set<String> set;
	private Map<Integer, String> map;
	
	
	
	public Employee() {
		super();
		System.out.println("NoArgumentEmployee.Employee()");
	}
	
	public List<Integer> getList() {
		return list;
	}

	public void setList(List<Integer> list) {
		this.list = list;
	}

	public Set<String> getSet() {
		return set;
	}

	public void setSet(Set<String> set) {
		this.set = set;
	}

	public Map<Integer, String> getMap() {
		return map;
	}

	public void setMap(Map<Integer, String> map) {
		this.map = map;
	}

	public Employee(int id, String name, String gender, Address address, List<Integer> list, Set<String> set,
			Map<Integer, String> map) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.address = address;
		this.list = list;
		this.set = set;
		this.map = map;
	}

	public int getId() {
		return id;
	
	}
	public void setId(int id) {
		this.id = id;
		System.out.println("Employee.setId()");
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
		System.out.println("Employee.setName()");

	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
		System.out.println("Employee.setGender()");

	
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", gender=" + gender + ", address=" + address + ", list="
				+ list + ", set=" + set + ", map=" + map + "]";
	}
	
	
	}
	
	

	
	
	
	
	
	
	
	
	
	
	
	

