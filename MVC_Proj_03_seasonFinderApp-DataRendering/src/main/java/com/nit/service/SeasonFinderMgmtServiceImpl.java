//Service Impl Class
package com.nit.service;

import java.time.LocalDate;

import org.springframework.stereotype.Service;

@Service("seasonService")
public class SeasonFinderMgmtServiceImpl implements ISeasonFinderMgmtService {

	@Override
	public String findSeason() {
		// B. logic to find current season name
			// Get System date
		LocalDate ld = LocalDate.now();
		
		//get current month of the year
		int mVal = ld.getMonthValue();
		
		if(mVal>=3 && mVal<=6)
			return "Summer Season";
		else if(mVal>=7 && mVal<=10)
			return "Rainy Season";
		else
			return "Winter Season";
	}

}
