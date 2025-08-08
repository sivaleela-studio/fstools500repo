package com.nt.sbeans;
import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("sf")
public class seasonfinder {
	//bean property
	@Autowired
	private LocalDate ldt;
	//b.method
	public String findSeason() 
	{
		//get current month
		int month=ldt.getMonthValue();
		if(month>=3 && month<=6)
			return "summer season";
		else if(month>=7 && month<=10)
			return "Rainy season";
		else
			return "Winter season";
		
		
	}

}
