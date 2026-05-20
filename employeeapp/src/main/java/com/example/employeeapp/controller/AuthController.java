package com.example.employeeapp.controller;

import org.springframework.security.authentication
.AuthenticationManager;

import org.springframework.security.authentication
.UsernamePasswordAuthenticationToken;

import org.springframework.web.bind.annotation
.PostMapping;

import org.springframework.web.bind.annotation
.RequestBody;

import org.springframework.web.bind.annotation
.RequestMapping;

import org.springframework.web.bind.annotation
.RestController;

import com.example.employeeapp.dto.AuthRequest;

import com.example.employeeapp.security.JwtUtil;

@RestController

@RequestMapping("/auth")
public class AuthController {

private final AuthenticationManager
authenticationManager;

public AuthController(
AuthenticationManager
authenticationManager) {

this.authenticationManager =
authenticationManager;
}

@PostMapping("/login")
public String login(
@RequestBody
AuthRequest authRequest) {

authenticationManager.authenticate(

new
UsernamePasswordAuthenticationToken(

authRequest.getUsername(),

authRequest.getPassword()));

return JwtUtil.generateToken(
authRequest.getUsername());
}
}
