class Vehicle {
    String brand;
    Vehicle(String brand) {
        this.brand = brand;
    }
    void showInfo() {
        System.out.println("Brand: " + brand);
    }
}

class Car extends Vehicle {
    int speed;
    Car(String brand, int speed) {
        super(brand);
        this.speed = speed;
    }
    void showInfo() {
        super.showInfo();
        System.out.println("Speed: " + speed + " km/h");
    }
}

class ElectricCar extends Car {
    int battery;
    ElectricCar(String brand, int speed, int battery) {
        super(brand, speed);
        this.battery = battery;
    }
    void showInfo() {
        super.showInfo();
        System.out.println("Battery: " + battery + " kWh");
    }
}

public class Lab3_VehicleDemo {
    public static void main(String[] args) {
        ElectricCar e = new ElectricCar("Tesla", 200, 75);
        e.showInfo();
    }
}
