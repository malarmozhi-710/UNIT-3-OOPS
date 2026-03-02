import java.util.*;
interface Rentable{

    public void details();
    public double calculateRent(int day);
}

abstract class Vehicle implements Rentable{
    String model;
    int year;
    double baserate;

    public Vehicle(String model,int year,double baserate){
        this.model=model;
        this.year=year;
        this.baserate=baserate;
    }
        public void basicInfo() {
        System.out.println("Model: " + model);
        System.out.println("Manufacturing year: "+year);
    }
}

class Car extends Vehicle{

     public Car(String model,int year,double baserate){
        super(model, year, baserate);
     }
     @Override
     public void details(){
        System.out.println("Car Details");
        basicInfo();
     }
     @Override
     public double calculateRent(int day){
        return baserate*day;
     }
}
class Bike extends Vehicle{

     public Bike(String model,int year,double baserate){
        super(model, year, baserate);
     }
     @Override
     public void details(){
        System.out.println("Bike Details");
        basicInfo();
     }
     @Override
     public double calculateRent(int day){
        return baserate*day;
    }
}
class Truck extends Vehicle{

     public Truck(String model,int year,double baserate){
        super(model, year, baserate);
     }
     @Override
     public void details(){
        System.out.println("Truck Details");
        basicInfo();
     }
     @Override
     public double calculateRent(int day){
        return baserate*day;
     }
}
public class vehicleRent {
    public static void main(String[] args){
Scanner sc = new Scanner(System.in);

        System.out.println("Enter the vehicle you want to rent:");
        System.out.println("1. Car");
        System.out.println("2. Bike");
        System.out.println("3. Truck");

        int n = sc.nextInt();

        System.out.println("Enter number of days:");
        int day = sc.nextInt();

        Vehicle v;

        if (n == 1) {
            v = new Car("Toyota", 2020, 1000);
        }
         else if (n == 2) {
            v = new Bike("Yamaha", 2022, 500);
        } 
        else {
            v = new Truck("Volvo", 2019, 2000);
        } 
        v.details();
        double rent = v.calculateRent(day);
        System.out.println("Total Rent: " + rent);

        sc.close();
    }
    
}
