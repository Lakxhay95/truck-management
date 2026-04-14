package TruckMgt;

import java.util.List;

public class TruckMgtApplication {
	public static void main(String[] args) {
		TruckService truckService = new TruckService();

		Truck kunal = new Truck("TATA", "2020", 10000, "Kunal");
		Truck lakshay = new Truck("Volvo", "2026", 10000, "Lakshay");
		Truck manas = new Truck("Ashok Leyland", "2018", 1000, "Manas");
		Truck neeraj = new Truck("Bharat Benz", "2022", 880, "Neeraj");

		// adding data into the db.
		truckService.addTruck(kunal);
		truckService.addTruck(lakshay);
		truckService.addTruck(manas);
		truckService.addTruck(neeraj);

		// fetch
		Truck truckbyID = truckService.getTruckById(2);
//		truckbyID.toString();
		System.out.println("Truck details: " +truckbyID);
//		System.out.println("{ ID = " +truckbyID.getId()+ ", NAME = " +truckbyID.getName()+ ", MODEL = " +truckbyID.getCapacity()+ ", DRIVER = " +truckbyID.getDriverName()+ " }");

		// updating truck data.
		truckbyID.setName("Eicher");
		truckService.updateTruck(truckbyID);
		System.out.println("Updated Truck: " +truckService.getTruckById(2));

		// get all truck
		List<Truck> allTruck = truckService.getAllTruck();
		System.out.println("All trucks in DB:");
		System.out.println(allTruck);

		// delete truck data
		truckService.deleteTruck(3);
		System.out.println("Data deleted by ID: 3");

		List<Truck> updatedList = truckService.getAllTruck();
		System.out.println(updatedList);
	}
}
