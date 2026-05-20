package com.example.employeeapp.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity //marks class as DB entity - table
@Table(name="employees")//table name for entity
public class Employee {

	@Id //primary key
	@GeneratedValue(strategy=GenerationType.IDENTITY) //gentype.idenity - autoincr to generate id values
	private long id;
	
	@NotEmpty(message = "Email cannot be empty")
	@Email(message = "Email should be valid")
	private String email;
	
	@NotEmpty(message = "Phone number cannot be empty")
	@Pattern(regexp = "\\d+", message = "Phone number should only contain digits")
	private String phone;
	
	@NotEmpty(message = "Address cannot be empty")
	private String address;
	
	public Employee() {}
	
	public Employee(String email,String phone,String address)
	{
		this.email=email;
		this.phone=phone;
		this.address=address;
	}
	
	public Long getId()
	{
		return id;
	}
	public String getEmail()
	{
		return email;
	}
	public void setEmail(String email)
	{
		this.email=email;
	}
	public String getPhone()
	{
		return phone;
	}
	public void setPhone(String phone)
	{
		this.phone=phone;
	}
	public String getAddress()
	{
		return address;
	}
	public void setAddress(String address)
	{
		this.address=address;
	}
}
