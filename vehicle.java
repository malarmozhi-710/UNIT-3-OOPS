class Vehicle {

    String brand;
    int speed;

    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }

    public void start() {
        System.out.println("Vehicle is starting...");
    }

    public void stop() {
        System.out.println("Vehicle is stopping...");
    }

    public void detail() {
        display();
    }
}

class Car extends Vehicle {

    String fuelType;
    int door;

    public Car(String brand, int speed, String fuelType, int door) {
        super(brand, speed);
        this.fuelType = fuelType;
        this.door = door;
    }

    @Override
    public void detail() {
        display();
        System.out.println("Fuel type: " + fuelType);
        System.out.println("No. of doors: " + door);
    }

    @Override
    public void start() {
        System.out.println("Car is starting");
    }

    public void playMusic() {
        System.out.println("Playing music in the car.");
    }
}

class Bike extends Vehicle {

    boolean hasGear;

    public Bike(String brand, int speed, boolean hasGear) {
        super(brand, speed);
        this.hasGear = hasGear;
    }

    @Override
    public void detail() {
        display();
        System.out.println("Has gear: " + hasGear);
    }

    @Override
    public void start() {
        System.out.println("Bike starts");
    }

    public void doWheelie() {
        System.out.println("Bike is doing a wheelie!");
    }
}

public class vehicle {

    public static void main(String[] args) {

        Vehicle v1 = new Car("Toyota", 120, "Petrol", 4);
        Vehicle v2 = new Bike("Yamaha", 100, true);

        v1.start();
        v1.stop();
        v1.detail();

        System.out.println();

        v2.start();
        v2.stop();
        v2.detail();

        System.out.println();

        Car car = new Car("Honda", 150, "Diesel", 4);
        car.playMusic();

        Bike bike = new Bike("Kawasaki", 180, true);
        bike.doWheelie();
    }
}