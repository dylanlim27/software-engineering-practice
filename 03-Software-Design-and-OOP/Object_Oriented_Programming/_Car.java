/*
 * 
 * Define a Car class consisting of three attributes:
 * model, colour, and odometer reading.
 * 
 */
import java.util.*;

class Car {
  
  // Attributes
  private String model, colour;
  private double odometer;
  private double totalDistance; // To track total distance traveled
  
  // Constructor
  public Car(String mod, String col, double odo) {
    model = mod;
    colour = col;
    odometer = odo;
    totalDistance = 0; // Initialize total distance
  }
  
  // Return the model of a Car object
  public String getModel() {
    return model;
  }
  
  // Return the colour of a Car object
  public String getColour() {
    return colour;
  }
  
  // Return the odometer value of a Car object
  public double getOdometer() {
    return odometer;  
  }

  // Set number of trips and update total distance
  public void setTrips(int trips, Scanner scanner) {
    for (int i = 1; i <= trips; i++) {
      System.out.print("Distance for trip " + i + ": ");
      double distance = scanner.nextDouble();
      updateOdometer(distance);  // Update odometer for each trip
      totalDistance += distance;  // Add distance to totalDistance
    }
  }
  
  // Update the odometer with the distance travelled
  public void updateOdometer(double distance) {
    odometer += distance; // Add distance to odometer
    while (odometer > 999.9) { // While the odometer exceeds 999.9
      odometer -= 1000; // Reset the odometer by subtracting 1000
    }
  }

  // Calculate distance per trip
  public double distancePerTrip(int trips) {
    return (trips > 0) ? totalDistance / trips : 0; // Average distance per trip
  }
}