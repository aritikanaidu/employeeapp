package com.example.employeeapp.entity;
import com.example.employeeapp.model.Employee;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.OneToOne;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name="users")
public class AppUser {

	@Id
	private String username;
	private String password;
	private String role;
	
	@OneToOne
	@JoinColumn(name="employee_id")
	private Employee employee;
	public  AppUser()
	{	}
	public  AppUser(String username,String password,String role,Employee employee)
	{
	this.username=username;
	this.password=password;
	this.role=role;
	this.employee=employee;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public Employee getEmployee() {
		return employee;
	}
	public void setEmployee(Employee employee) {
		this.employee = employee;
	}
	
	
	
}
