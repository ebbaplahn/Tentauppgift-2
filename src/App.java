public class App {
    public static void main(String[] args) {
        Employee mary = new Employee("Mary", 50000);
        Employee gary = new Employee("Gary", 60000);

        Car car1 = new Car("Saab", 120);
        Car car2 = new Car("Volvo", 130);

        mary.setDrivenCar(car1);
        car1.addDriver(mary);

        gary.setDrivenCar(car1);
        car1.addDriver(gary);

        mary.setDrivenCar(car2);
        car2.addDriver(mary);

        gary.setOwnedCar(car1);
        car1.setOwner(gary);

        System.out.println("Saab körs av: ");
        for (Employee driver : car1.getDrivers()){
            System.out.println(driver.getName());
        }
        System.out.println("Volvo körs av: ");
        for (Employee driver : car2.getDrivers()){
            System.out.println(driver.getName());
    }
        System.out.println("Gary äger: " + car1.getBrand());

}
}
