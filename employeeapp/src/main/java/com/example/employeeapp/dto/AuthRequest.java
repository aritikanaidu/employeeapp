package com.example.employeeapp.dto; //transfer data bw client and server

public class AuthRequest { //receive , store, access data
	
	private String username;
	private String password;
	
	public String getUsername()
	{
		return username;
	}
	
	public void setUsername(String username)
	{
		this.username=username;
	}
	
	public String getPassword()
	{
		return password;
	}
	
	public void setPassword(String password)
	{
		this.password=password;
	}

}
