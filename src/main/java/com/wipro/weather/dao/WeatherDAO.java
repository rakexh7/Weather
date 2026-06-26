package com.wipro.weather.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.util.DBUtil;

public class WeatherDAO {
	private Connection con=null;
        public String createForecast(WeatherBean weatherBean) {
        	int result=0;
        	try {
        		
        		Connection con = DBUtil.getConnection();
        		PreparedStatement ps=con.prepareStatement("INSERT INTO WEATHER_TBL(?,?,?,?,?,?,?)");
        		ps.setString(1,weatherBean.getReportId());
        		ps.setString(2,weatherBean.getLocation());
        		ps.setDate(3,weatherBean.getDate());
        		ps.setInt(4,weatherBean.getTemperature());
        		ps.setInt(5,weatherBean.getHumidity());
        		ps.setString(6,weatherBean.getWind());
        		ps.setString(7,weatherBean.getForecast());
        		result=ps.executeUpdate();
        }catch (Exception e) {
        	System.out.println(e);
        }
			return result==1? "SUCCESS":" FAIL";
}
			
	public WeatherBean fetchForecast(String location,Date date) {
		int result=0;
		try {
			Connection con=DBUtil.getConnection();
			PreparedStatement pst=con.prepareStatement("SELECT * from weather_tbl where Location=? and Date=?");
			pst.setString(1,location);
			pst.setDate(2,date);
			ResultSet rs=pst.executeQuery();
			
			WeatherBean weatherBean =new WeatherBean();
			weatherBean.setReportId(rs.getString("reportId"));
			weatherBean.setLocation(rs.getString("location"));
			weatherBean.setDate(rs.getDate("date"));
			weatherBean.setHumidity(rs.getInt("humidity"));
			weatherBean.setTemperature(rs.getInt("temperature"));
			weatherBean.setWind(rs.getString("wind"));
			weatherBean.setForecast(rs.getString("forecast"));
			
			return weatherBean;
			
		}catch (Exception e) {
			System.out.println(e);
		}
		return null;
		
	}
	
public String generateReportId(String location,Date date) {
	String Report_ID=null;
	try {
		Connection con=DBUtil.getConnection();
		PreparedStatement prst=con.prepareStatement("SELECT weather_seq.NEXTVAL FROM DUAL;");
		ResultSet rs=prst.executeQuery();
		int seq_no=0;
		if(rs.next()) {
			seq_no=rs.getInt(1);
		}
		
		String Location=location.substring(0,2).toUpperCase();
		DateFormat format=new SimpleDateFormat("yyyyMMdd"); 
		String temp=format.format(date); 
		Report_ID=temp+Location+seq_no;
		return Report_ID;
	}catch (Exception e) {
		System.out.println(e);
	}
	return Report_ID;
	
}
public boolean reportExists(String location,Date date) {
	WeatherDAO weatherDAO=new WeatherDAO();
	WeatherBean rs=weatherDAO.fetchForecast(location, date);
	if(rs==null) {
		return false;
	}
	else {
	  return true;
	}
}
}
