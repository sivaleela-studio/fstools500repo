package com.nt;

import java.time.LocalDate;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

import com.nt.sbeans.WeekFinder;

@SpringBootApplication
public class DayFinderApplication 
{
	@Bean
	public LocalDate date()
	{
		return LocalDate.now();
	}

	public static void main(String[] args) 
	{
		 ApplicationContext ctx = SpringApplication.run(DayFinderApplication.class, args);
		 WeekFinder wk=ctx.getBean("xyz", WeekFinder.class);
		 Scanner sc = new Scanner(System.in);
		 System.out.println("enter the day ::");
		 String day=sc.next();
		 wk.FindDay(day);
		 
	}

}
