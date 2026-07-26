/*
 * 
 * This program uses the Car class. It reads in a car's information,
 * creates a Car object, reads a list of trips, updates the odometer reading,
 * and computes the average distance travelled per trip.
 * 
 */
import java.util.*;

class TestCar {
  
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
        
    System.out.print("Enter model: ");
    String model = scanner.nextLine();
    
    System.out.print("Enter colour: ");
    String colour = scanner.nextLine();
    
    System.out.print("Enter odometer value: ");
    double odometer = scanner.nextDouble();
    
    // Create a car object with 3 values read
    Car car = new Car(model, colour, odometer);

    System.out.print("Enter the number of trips: ");
    int trips = scanner.nextInt();
    car.setTrips(trips, scanner); 

    System.out.println("Model: " + car.getModel());
    System.out.println("Colour: " + car.getColour());
    System.out.println("Odometer: " + String.format("%.1f", car.getOdometer()));
    System.out.println("Trips: " + trips);
    System.out.println("Distance per trip: " + String.format("%.1f", car.distancePerTrip(trips)));
    
    scanner.close(); // Close the scanner to prevent resource leak
  }
}