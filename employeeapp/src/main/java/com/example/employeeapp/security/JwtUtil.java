package com.example.employeeapp.security;
import java.security.Key;
import java.util.Date;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
public class JwtUtil {
	
	private static final String SECRET="mysecretkeymysecretkeymysecretkey12345"; //sign and verify token, prevent tampering 
	private static final Key key=Keys.hmacShaKeyFor(SECRET.getBytes()); //byte - key obj
	public static String generateToken(String username)
	{
		return Jwts.builder().setSubject(username).setIssuedAt(new Date()).setExpiration(new Date(System.currentTimeMillis()+1000*60*60)).signWith(key,SignatureAlgorithm.HS256).compact();
	    //adds sub,time,exp,sign  who it belongs to      token creation time       token expiry time                                          signature of key using algo hmac sha-256    string token 
	}
	
	public static String extractUsername(String token)
	{
		return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody().getSubject();
	}

	public static boolean validateToken(String token)
	{
		try {
			Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
			return true;
		}
		catch (Exception e)
		{
			return false;
		}
	}
}

