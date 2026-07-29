class Vehicle {

    String brand;
    int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }
}


class Car extends Vehicle {

    String model;

    Car(String brand, int speed, String model) {
        super(brand, speed);
        this.model = model;
    }
}


class ElectricCar extends Car {

    int batteryCapacity;

    ElectricCar(String brand, int speed,
                String model, int batteryCapacity) {

        super(brand, speed, model);
        this.batteryCapacity = batteryCapacity;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Model: " + model);
        System.out.println("Battery: " + batteryCapacity + " kWh");
    }
}


public class task4 {
    public static void main(String[] args) {

        ElectricCar e =
                new ElectricCar("Tesla",200,"Model S",100);

        e.display();
    }
}