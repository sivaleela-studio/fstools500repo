package com.nt.sbeans;

import java.time.DayOfWeek;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("sf")
public class WeekFinder {
	//bean property
	@Autowired
	private LocalDate ldt;
	//b.method
	public String findWeekDay()
	{
		// get current week
	DayOfWeek today=ldt.getDayOfWeek();
	if(today==DayOfWeek.SATURDAY&& today==DayOfWeek.SUNDAY)
		return "enjoy the weekend";
	else
		return "WorkingDay";
	}

}
