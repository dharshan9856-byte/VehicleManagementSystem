package com.vehicle.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.vehicle.config.DBConnection;
import com.vehicle.model.Vehicle;

public class VehicleDAO {
	public void addVehicle(Vehicle v) throws Exception {
		System.out.println("addVehicle started");
		 Connection con = DBConnection.getConnection();

		 PreparedStatement ps =
		 con.prepareStatement("insert into vehicle values(?,?,?,?,?,?)");

		 ps.setString(1,v.getVehicleNumber());
		 ps.setString(2,v.getOwnerName());
		 ps.setString(3,v.getBrandName());
		 ps.setString(4,v.getModel());
		 ps.setString(5,v.getInsuranceType());
		 ps.setString(6,v.getFuelType());

		 ps.executeUpdate();
		}

		public String searchVehicle(String vehicleNumber) throws Exception {
			String ownerName="";
		 Connection con = DBConnection.getConnection();

		 PreparedStatement ps =
		 con.prepareStatement("select * from vehicle where vehicleNumber=?");

		 ps.setString(1,vehicleNumber);

		 ResultSet rs = ps.executeQuery();

		 while(rs.next()) {
			 ownerName = rs.getString("ownerName");
		 }
		 return ownerName;
		}

		public void updateVehicle(String vehicleNumber,String ownerName) throws Exception {
			System.out.println("updateVehicle started");
		 Connection con = DBConnection.getConnection();

		 PreparedStatement ps =
		 con.prepareStatement(
		 "update vehicle set ownerName=? where vehicleNumber=?");

		 ps.setString(1,ownerName);
		 ps.setString(2,vehicleNumber);

		 ps.executeUpdate();
		}

		public void deleteVehicle(String vehicleNumber) throws Exception {
			System.out.println("deleteVehicle started");
		 Connection con = DBConnection.getConnection();

		 PreparedStatement ps =
		 con.prepareStatement(
		 "delete from vehicle where vehicleNumber=?");

		 ps.setString(1,vehicleNumber);

		 ps.executeUpdate();
		}
}
