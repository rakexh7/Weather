package com.wipro.weather.service;

import com.wipro.weather.util.InvalidInputException;

import java.sql.Date;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.dao.WeatherDAO;

public class Administrator {
            public String addForecast(WeatherBean weatherBean) throws InvalidInputException {
            	
            	if(weatherBean==null || 
            			weatherBean.getLocation()==null ||weatherBean.getLocation().trim().isEmpty()||
            			weatherBean.getDate() ==null)
            	{
            		throw new InvalidInputException("Invalid Input");
            	}
            	if(weatherBean.getLocation().length() <2) {
            	 throw new InvalidInputException("Invalid Location");
            	}
            	Date currentDate = new Date(System.currentTimeMillis());
            	if (!weatherBean.getDate().after(currentDate)) {
            	    throw new InvalidInputException("INVALID DATE");
            	}
            	WeatherDAO dao=new WeatherDAO();
            	if(dao.reportExists(weatherBean.getLocation(),weatherBean.getDate())) {
            		return ("ALREADY EXISTS");
            	}
            	
            	String ReportID=dao.generateReportId(weatherBean.getLocation(),weatherBean.getDate());
            	weatherBean.setReportId(ReportID);
            		return(dao.createForecast(weatherBean));}
            		
            		public WeatherBean viewForecast(String location, Date date)
            		        throws InvalidInputException {

            		    if (location == null || location.trim().isEmpty() || date == null) {
            		        throw new InvalidInputException("INVALID INPUT");
            		    }

            		    WeatherDAO dao = new WeatherDAO();

            		    return dao.fetchForecast(location, date);
            		}
            		

}
