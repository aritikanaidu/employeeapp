package com.example.employeeapp.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.employeeapp.model.Employee;
import com.example.employeeapp.repository.EmployeeRepository;
@Service//business logic
public class EmployeeService {
	
 @Autowired //repo obj
 private EmployeeRepository repository;
 
 public List<Employee> getAllEmployees()
 {
	 return repository.findAll();
 }
 
 public Employee saveEmployee(Employee employee)
 {
	 return repository.save(employee);
 }
 public Employee updateEmployee(Long id,Employee emp)
 {
	 Employee existing=repository.findById(id).orElse(null);
	 
	 if(existing!=null)
	 {
		 existing.setEmail(emp.getEmail());
		 existing.setPhone(emp.getPhone());
		 existing.setAddress(emp.getAddress());
		 
		 return repository.save(existing);
	 }
	 return null;
 }
 
 public void deleteEmployee(Long id)
 {
	 repository.deleteById(id);
 }
 

}
