/*
 * 
 * This program contains a Lift class that models a lift.
 * 
 */

class Lift {

  private int currLevel;  
  private int distance;   

  private final int SPEED = 2; 

  public Lift() {
      this.currLevel = 1;
      this.distance = 0;
  }

  public void move(int fromLevel, int toLevel) {
      int travelDistance = Math.abs(currLevel - fromLevel) + Math.abs(fromLevel - toLevel);
      this.distance += travelDistance;
      this.currLevel = toLevel;
  }

  public int getLevel() {
      return this.currLevel;
  }

  public int getTime() {
      return this.distance * SPEED;
  }
}
