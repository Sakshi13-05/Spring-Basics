package com.example.demo;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.*;

import org.springframework.boot.autoconfigure.SpringBootApplication;

// class-Main
@SpringBootApplication
public class NewApplication {
	public static void main(String[] args) throws JsonProcessingException {
		String item = "Masala Tea";
		int quantity = 2;

		System.out.println("Application Ready ... Here is the order");
		System.out.println("Item is " + item);
		System.out.println("Quantity is " + quantity);

		ObjectMapper mapper = new ObjectMapper();
		Map<String, Object> map = Map.of(
				"course", "Udemy",
				"lesson", "512",
				"hours", "23");

		String json = mapper.writeValueAsString(map);
		System.out.println(json);

	}
}
