package example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@SpringBootApplication
@RestController
public class demo {
	public static void main(String [] args) {
		SpringApplication.run(demo.class, args);
	}
	
	@GetMapping("/hello....!")
	public String sayhello() {
		return "Hello this is Ravi teja ...!";
	}
}
