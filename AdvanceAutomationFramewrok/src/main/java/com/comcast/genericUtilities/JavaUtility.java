package com.comcast.genericUtilities;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.UUID;

public class JavaUtility {
	
	public int getRandomNumber() {
		Random ran = new Random();
		int ranInt = ran.nextInt(1000);
		return ranInt;
		}
	
		public String getCurrentDate() {
		Date date = new Date();
		SimpleDateFormat sif = new SimpleDateFormat("dd-MM-yyyy");
		String currDate = sif.format(date);
		return currDate;
		
		}
		public String toGetRequiredDate(int days) {
		Date date = new Date();
		SimpleDateFormat sif = new SimpleDateFormat("dd-MM-yyyy");
		String currDate = sif.format(date);
		Calendar cal = sif.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String dateRequired = sif.format(cal.getTime());
		return dateRequired;
		}
		
		// To generate 10 digi Num
		public long getTenDigitRandomNumber() {
		Random ran = new Random();
		long number = 1000000000L + (long) (ran.nextDouble() * 9999999999L);
		return number;
		}
		
		public String getRandomString()
		{
			String str = UUID.randomUUID().toString().replaceAll("-", "").replaceAll("\\d","").substring(0,4);
			return str;
			
		}
		}