package com.example.employeeapp.controller;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.employeeapp.model.Employee;
import com.example.employeeapp.service.EmployeeService;
@RestController //marks class as restapi controller returns json
@RequestMapping("/employees") //base url for all apis
public class EmployeeController {
	
	@Autowired //injects obj into controller
	private EmployeeService service;
	
	@GetMapping //fetch data
	public List<Employee> getAllEmployees(){
		return service.getAllEmployees();
	}
	
	@PostMapping //create data 
	//@valid - trigger bean validation
	public Employee createEmployee(@Valid @RequestBody Employee employee) //json to java obj
	{
		return service.saveEmployee(employee);
	}
	
	@PutMapping("/{id}") //update data
	public Employee updateEmplyee(@PathVariable Long id,@Valid @RequestBody Employee emp)
	{
		return service.updateEmployee(id, emp);
	}
	
	@DeleteMapping("/{id}") //delete data
	public String deleteEmployee(@PathVariable Long id) //extract value from url path
	{
		service.deleteEmployee(id);
		return "Deleted Successfully";
	}
	
	

}
