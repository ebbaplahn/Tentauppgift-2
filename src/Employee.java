public class Employee {
    
    private String name; 
    private double salary;
    private Car drive; 
    private Car own;

    public Employee() {

}
public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getSalary() {
        return this.salary;
}

    public String getName() {
        return this.name;
    }
    public void setSalary(double salary) {
        this.salary = salary;
}   
    public Car getOwnedCar() {
        return this.own;
    }
    public void setOwnedCar(Car own) {
        this.own = own;
}
    public Car getDrivenCar() {
        return this.drive;
    }
    public void setDrivenCar(Car drive) {
        this.drive = drive;
} 
}
