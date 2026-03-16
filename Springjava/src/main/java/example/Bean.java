package example;

import org.springframework.stereotype.Component;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScans;


@Component 
public class Bean {
	public int add(int a, int b) {
		return a + b;
	}
	
	public static void main(String[] args) {
		ApplicationContext ctxt = new AnnotationConfigApplicationContext(Bean.class);
		Bean bn = ctxt.getBean(Bean.class);
		System.out.println(bn.add(10, 65));
	}
}


