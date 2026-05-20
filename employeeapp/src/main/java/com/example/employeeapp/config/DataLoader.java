package com.example.employeeapp.config;

import org.springframework.boot.CommandLineRunner;

import org.springframework.stereotype.Component;

import org.springframework.security.crypto
.password.PasswordEncoder;

import com.example.employeeapp.entity.AppUser;

import com.example.employeeapp.model.Employee;

import com.example.employeeapp.repository
.UserRepository;

import com.example.employeeapp.repository
.EmployeeRepository;

@Component
public class DataLoader
implements CommandLineRunner {

private final UserRepository
userRepository;

private final EmployeeRepository
employeeRepository;

private final PasswordEncoder
encoder;

public DataLoader(

UserRepository userRepository,

EmployeeRepository
employeeRepository,

PasswordEncoder encoder) {

this.userRepository =
userRepository;

this.employeeRepository =
employeeRepository;

this.encoder = encoder;
}

@Override
public void run(String... args)
throws Exception {

// SYSTEMS ENGINEER

Employee employee1 =
new Employee();

employee1.setEmail(
"ritika@gmail.com");

employee1.setPhone(
"9999999999");

employee1.setAddress(
"Vizag");

employee1 =
employeeRepository
.save(employee1);

AppUser user1 =
new AppUser(

"ritika",

encoder.encode(
"ritika123"),

"SYSTEMS_ENGINEER",

employee1);

userRepository.save(user1);


// MANAGER

Employee employee2 =
new Employee();

employee2.setEmail(
"manager@gmail.com");

employee2.setPhone(
"8888888888");

employee2.setAddress(
"Hyderabad");

employee2 =
employeeRepository
.save(employee2);

AppUser user2 =
new AppUser(

"manager1",

encoder.encode(
"manager123"),

"MANAGER",

employee2);

userRepository.save(user2);
}
}
