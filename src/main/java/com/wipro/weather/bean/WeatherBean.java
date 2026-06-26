package com.wipro.weather.bean;

import java.sql.Date;

public class WeatherBean {
         private String reportId;
         private String location;
         private Date date;
         private int humidity;
         private int temperature;
         private String wind;
         private String forecast;
		 public WeatherBean(String reportId, String location, Date date, int humidity, int temperature, String wind,
				String forecast) {
			super();
			this.reportId = reportId;
			this.location = location;
			this.date = date;
			this.humidity = humidity;
			this.temperature = temperature;
			this.wind = wind;
			this.forecast = forecast;
		 }
		 public WeatherBean() {
			// TODO Auto-generated constructor stub
		}
		 public String getReportId() {
			 return reportId;
		 }
		 public void setReportId(String reportId) {
			 this.reportId = reportId;
		 }
		 public String getLocation() {
			 return location;
		 }
		 public void setLocation(String location) {
			 this.location = location;
		 }
		 public Date getDate() {
			 return date;
		 }
		 public void setDate(Date date) {
			 this.date = date;
		 }
		 public int getHumidity() {
			 return humidity;
		 }
		 public void setHumidity(int humidity) {
			 this.humidity = humidity;
		 }
		 public int getTemperature() {
			 return temperature;
		 }
		 public void setTemperature(int temperature) {
			 this.temperature = temperature;
		 }
		 public String getWind() {
			 return wind;
		 }
		 public void setWind(String wind) {
			 this.wind = wind;
		 }
		 public String getForecast() {
			 return forecast;
		 }
		 public void setForecast(String forecast) {
			 this.forecast = forecast;
		 }
}
