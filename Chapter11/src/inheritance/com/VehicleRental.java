package inheritance.com;
class Vehicle {
	private String plate;
	private double dailyRate;
	
	Vehicle(String plate, double dailyRate){
		this.plate = plate;
		this.dailyRate = dailyRate;
	}
	public double getRentalCost(int days) {
		return dailyRate * days;
	}
	@Override
	public String toString() {
		return "Vehicle [plate=" + plate + ", rate=" + dailyRate;
	}
}

class Car extends Vehicle {
	int seats;
	

	Car(String plate, double dailyRate, int seats){
		super(plate, dailyRate);
		this.seats = seats;
	}
	@Override
	public double getRentalCost(int days) {
		return super.getRentalCost(days);
	}
	@Override
	public String toString() {
		return super.toString() + ", seats=" + seats + "]";
	}
	
}
class Truck extends Vehicle{

	double loadCapacity;
	
	Truck(String plate, double dailyRate, double loadCapacity){
		super(plate, dailyRate);
		this.loadCapacity = loadCapacity;
	}
	
	@Override
	public double getRentalCost(int days) {
		return super.getRentalCost(days) + 500;
	}
	@Override
	public String toString() {
		return super.toString() + ", loadCapacity= " + loadCapacity + "]";
	}

}
class Motorcycle extends Vehicle {
	boolean hasSideCar;

	Motorcycle( String plate, double dailyRate, boolean hasSideCar){
		super(plate, dailyRate);
		this.hasSideCar = hasSideCar;
	}
	@Override
	public double getRentalCost(int days) {
		if(hasSideCar) {
		return super.getRentalCost(days) + 200;
		}else {
			return super.getRentalCost(days);
		}
	}
	@Override
	public String toString() {
		return super.toString() + ", hasSideCar= "+ hasSideCar;
	}

}
public class VehicleRental {
	 static void showDetails(Vehicle v) {
	        if (v instanceof Car) {
	            System.out.println("Seats capacity: " + ((Car) v).seats);
	        } else if (v instanceof Truck) {
	            System.out.println("Load capacity: " + ((Truck) v).loadCapacity);
	        } else if (v instanceof Motorcycle) {
	            System.out.println("Has sidecar: " + ((Motorcycle) v).hasSideCar);
	        }
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vehicle[] vehicles = {
			    new Car("ABC123", 1000, 4),
			    new Truck("TRK456", 2000, 5000),
			    new Motorcycle("MOTO789", 500, true)
			};
		
		 for (Vehicle v : vehicles) {
		        System.out.println(v + " cost for 3 days: " + v.getRentalCost(3));
		        showDetails(v);
		    }
	}

}
