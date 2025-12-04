package com.telusko.RESTApi1.rest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.telusko.RESTApi1.service.IGreetingService;
import com.telusko.RESTApi1.service.Tourist;

@WebMvcTest(GreetingRestController2.class)
public class GreetingRestController2Test 
{
	@MockBean
	private IGreetingService service;
	
	@Autowired
	private MockMvc mockMvc;
	
	
	@Test
	@Disabled
	public void testGenerateGreetingsUnit() throws Exception
	{
		//Mocking
		Mockito.when(service.generateGreeting()).thenReturn("Good Evening");
		
		//RequestObject
		MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.get("/greet");
		
		ResultActions result = mockMvc.perform(requestBuilder);
		
		MvcResult mvcResult = result.andReturn();
		
		MockHttpServletResponse response = mvcResult.getResponse();
		
		int status=response.getStatus();
		
		//Unit testing // assertions
		assertEquals(200,status);
		
	}
	@Test
	public void testAddTouristInfo() throws Exception
	{
		//Mocking
		Mockito.when(service.acceptTourist(ArgumentMatchers.any())).thenReturn(true);
		
		Tourist t=new Tourist(101, "Rohan", "Bengaluru");
		ObjectMapper mapper=new ObjectMapper();
		String json=mapper.writeValueAsString(t);
		
		MockHttpServletRequestBuilder requestBuilder = MockMvcRequestBuilders.post("/addtourist")
														.contentType(MediaType.APPLICATION_JSON)
														.content(json);

		
		ResultActions result = mockMvc.perform(requestBuilder);
		
		MvcResult mvcResult = result.andReturn();
		
		MockHttpServletResponse response = mvcResult.getResponse();
		
		int status=response.getStatus();
		System.out.println(status);
		
		//Unit testing // assertions
		assertEquals(200,status);
		
		
		
		
		
	}

}
