package com.techpixe;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
@RestController
//@RequestMapping("")
public class BookmyshowServiceApplication {
	@Autowired
	private RestTemplate restTemplate;

	public static void main(String[] args) {
		SpringApplication.run(BookmyshowServiceApplication.class, args);
	}
	
	@GetMapping("/book")
	public String bookmyshow()
	{
		String result1 = restTemplate.getForObject("http://localhost:7171/notification/send", String.class);
		String result2 = restTemplate.getForObject("http://localhost:8181/paytm/pay", String.class);
		return result1+" "+result2;
	}
	
	@Bean
	public RestTemplate getRestTemplate()
	{
		return new RestTemplate();
	}

}
