package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Vehicle {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String ownerName;
	private String vehicleNO;
	private String model;
	private int registrationYear;
	
	public Vehicle() {
		
	}
	
	public Vehicle(String ownerName , String vehicleNO , String model , int registrationYear) {
		this.ownerName = ownerName;
		this.vehicleNO = vehicleNO;
		this.model = model;
		this.registrationYear = registrationYear;	
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getOwnerName() {
		return ownerName;
	}
	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}
	public String getVehicleNO() {
		return vehicleNO;
	}
	public void setVehicleNO(String vehicleNum) {
		this.vehicleNO = vehicleNum;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public int getRegistrationYear() {
		return registrationYear;
	}
	public void setRegistrationYear(int registrationYear) {
		this.registrationYear = registrationYear;
	}
	
	@Override
	public String toString() {
		return "Vehicle [id=" + id + ", ownerName=" + ownerName + ", vehicleNO=" + vehicleNO + ", model=" + model
				+ ", registrationYear=" + registrationYear + "]";
	}
	
}
