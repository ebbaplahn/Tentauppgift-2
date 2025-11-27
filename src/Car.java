import java.util.ArrayList;

public class Car {
    private String brand; 
    private int speed; 
    private Employee owner; 
    private ArrayList<Employee> driver;

    public Car() {
        this.driver = new ArrayList<>();

}
    public Car(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
        this.driver = new ArrayList<>();
    }
    public void setOwner(Employee owner) {
        this.owner = owner;
    }
    public Employee getOwner() {
        return this.owner;
    }
    public void setOwners(Employee owner) {
        this.owner = owner;
    }
    public void addDriver(Employee driver) {
        this.driver.add(driver);
    }
  public ArrayList<Employee> getDrivers() {
        return this.driver;
    }
    public String getBrand() {
        return this.brand;
    }
    public int getSpeed() {
        return this.speed;

}
}