package com.nt;

import java.time.LocalDate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.nt.sbeans.WeekFinder;

@SpringBootApplication
public class Application12Application {
	@Bean(name="id")
	public LocalDate createDate() {
		return LocalDate.now();
		
	}

	public static void main(String[] args) {
		ConfigurableApplicationContext ctx = SpringApplication.run(Application12Application.class, args);
		// get target spring bean class obj
		WeekFinder finder=ctx.getBean("sf",WeekFinder.class);
		// invoke the ioc container
		String week=finder.findWeekDay();
		System.out.println(week);
		ctx.close();
		
		
		
		
	}

}
