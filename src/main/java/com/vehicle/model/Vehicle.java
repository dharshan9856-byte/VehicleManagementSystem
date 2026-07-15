package com.vehicle.model;

public class Vehicle {
    private String vehicleNumber;
    private String ownerName;
    private String brandName;
    private String model;
    private String insuranceType;
    private String fuelType;
	public Vehicle(String vehicleNumber, String ownerName, String brandName, String model, String insuranceType,
			String fuelType) {
		super();
		this.vehicleNumber = vehicleNumber;
		this.ownerName = ownerName;
		this.brandName = brandName;
		this.model = model;
		this.insuranceType = insuranceType;
		this.fuelType = fuelType;
	}
	public String getVehicleNumber() {
		return vehicleNumber;
	}
	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}
	public String getOwnerName() {
		return ownerName;
	}
	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}
	public String getBrandName() {
		return brandName;
	}
	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getInsuranceType() {
		return insuranceType;
	}
	public void setInsuranceType(String insuranceType) {
		this.insuranceType = insuranceType;
	}
	public String getFuelType() {
		return fuelType;
	}
	public void setFuelType(String fuelType) {
		this.fuelType = fuelType;
	}
	
}
