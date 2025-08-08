package com.nt.sbeans;

import java.time.DayOfWeek;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("xyz")
public class WeekFinder {
	@Autowired
	private LocalDate date;
	
	public void FindDay(String weekName) 
	{
		// get current week
		DayOfWeek today=DayOfWeek.valueOf(weekName.toUpperCase());
		
		if(today==DayOfWeek.SATURDAY || today==DayOfWeek.SUNDAY)
		{
			System.out.println("enjoy the weekend");
		}
		else
		{
			System.out.println("WorkingDay");
		}

		
	}
	

}

