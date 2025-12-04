package com.telusko.RESTApi1.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.telusko.RESTApi1.service.IGreetingService;
import com.telusko.RESTApi1.service.Tourist;

@RestController
public class GreetingRestController2 
{
	@Autowired
	private IGreetingService service;
	
	@GetMapping("/greet")
	public ResponseEntity<String> generateGreetings()
	{
		String response=service.generateGreeting();
		return new ResponseEntity<String>(response, HttpStatus.OK);
	}
	
	@PostMapping("/addtourist")
	public ResponseEntity<String> addTouristInfo(@RequestBody Tourist tourist)
	{
		Boolean status=service.acceptTourist(tourist);
		String msg=null;
		
		if(status)
		{
			msg="Tourist data added and request is conisdered";
			return new ResponseEntity<String>(msg, HttpStatus.OK);
		}
		else
		{
			msg="Tourist data couldn't be added and request is not conisdered";
			return new ResponseEntity<String>(msg, HttpStatus.OK);
		}
		
	}
	
}
