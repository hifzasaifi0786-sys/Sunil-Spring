package com.learning.entity;

//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//import lombok.ToString;

//@NoArgsConstructor
//@AllArgsConstructor
//@ToString(exclude = "city")//city include nhi hoge 	
//@Setter
//@Getter	

//@Data
//@AllArgsConstructor
//@NoArgsConstructor

public class Address {

private String city,state;

public Address() {
	super();
System.out.println("NoArgumentAddress()");
}

public Address(String city, String state) {
	super();
	this.city = city;
	this.state = state;
System.out.println("ArgumentConstructorAddresss(2)");

}

public String getCity() {
	return city;
}

public void setCity(String city) {
	this.city = city;
System.out.println("Addrsess.setCity(add)");
}

public String getState() {
	return state;
}

public void setState(String state) {
	this.state = state;
System.out.println("Address.setState(add)");
}

@Override
public String toString() {
	return "Address [city=" + city + ", state=" + state + "]";
}	







}
