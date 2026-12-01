package com.example;

import java.beans.BeanProperty;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Models.DataLoader;

@RestController
@SpringBootApplication
public class App {

	@RequestMapping("/home")
	String home() {
		return "Hello World!";
	}

	public static void main(String[] args) {

		SpringApplication.run(App.class, args);
		DataLoader.getFullCellPhoneInventory();
	}

}
