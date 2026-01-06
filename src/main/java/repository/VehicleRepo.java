package repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import entity.Vehicle;
import util.VehicleUtil;

public class VehicleRepo {
	private static SessionFactory factory = VehicleUtil.getSessionFactory();

//	Add new vehicle
	public void addVehicle(Vehicle v) {
		Session session = factory.openSession();
		Transaction tx = session.beginTransaction();

		session.persist(v);
		tx.commit();
		session.close();

		System.out.println("Vehicle Added Successfully ... ");
	}

//	 Search by model or year
	public void searchVehicle(String model, int year) {
	    Session session = factory.openSession();

	    String hql = "from Vehicle where "
	               + "(:model = '' or model = :model) and "
	               + "(:year = 0 or registrationYear = :year)";

	    List<Vehicle> list = session.createQuery(hql, Vehicle.class)
	            .setParameter("model", model)
	            .setParameter("year", year)
	            .getResultList();

	    if (list.isEmpty())
	        System.out.println("No vehicles found!");
	    else
	        list.forEach(System.out::println);

	    session.close();
	}


//	Update Vehicle Number
	public void updateVehicle(int id, String newVehicleNo) {
		Session session = VehicleUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();

		Vehicle v = session.find(Vehicle.class, id);

		if (v != null) {
			v.setVehicleNO(newVehicleNo);
			System.out.println("Vehicle Number Updated Successfully for ID: " + id);
		} else {
			System.out.println("Vehicle  Not Found");

		}
		tx.commit();
		session.close();
	}

//	Delete By ID
	public void deleteVehicleByID(int id) {
		Session session = VehicleUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();

		Vehicle v = session.find(Vehicle.class, id);

		if (v != null) {
			session.remove(v);
			System.out.println("Vehicle Remove Successfully !! ID : " + id);
		} else {
			System.out.println("Vehicle not found with ID: " + id);
		}
		tx.commit();
		session.close();
	}

}
