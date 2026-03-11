package com.klef.HQL;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="user_table")
public class User {
	@Id
	@Column(name="uid")
private int id;
	@Column(name = "uname",length =50 ,nullable = false)
private String name;
	@Column(name = "upassword",length =50 ,nullable = false)
private String password;
	@Column(nullable=true)
private String email;
	@Column(length = 20,nullable = false,unique=true)
private String contact;
	private int marks;

public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getContact() {
	return contact;
}
public void setContact(String contact) {
	this.contact = contact;
}
@Override
public String toString() {
	return "user [id=" + id + ", name=" + name + ", password=" + password + ", email=" + email + ", contact=" + contact
			+ "]";
}
public int getMarks() {
	return marks;
}
public void setMarks(int marks) {
	this.marks = marks;
}

}