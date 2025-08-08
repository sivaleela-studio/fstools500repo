package com.nt;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.nt.sbeans.seasonfinder;

@SpringBootApplication
public class Application1Application {
	@Bean(name="id")
	public LocalDate createDate() {
		return LocalDate.now();
		
}
   public static void main(String[] args) {
		ApplicationContext ctx = SpringApplication.run(Application1Application.class, args);
		// get target spring bean class obj
		seasonfinder finder=ctx.getBean("sf",seasonfinder.class);
		//invoke the b.method
		String seasonName=finder.findSeason();
		System.out.println("Season Name::"+seasonName);
		// close the ioc container
		((ConfigurableApplicationContext)ctx).close();
		
	}
}
