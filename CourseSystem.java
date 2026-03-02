import java.util.Scanner;

class Course {
    protected String name;
    protected int duration;    
    protected int feePerWeek;    

    public Course(String name, int duration, int feePerWeek) {
        this.name = name;
        this.duration = duration;
        this.feePerWeek = feePerWeek;
    }

    public void CourseDetails() {
        System.out.println("Course Name: " + name);
        System.out.println("Course Duration: " + duration + " weeks");
        System.out.println("Fee per Week: " + feePerWeek);
    }

    public double calculateFee() {
        return duration * feePerWeek;   
    }
}

class Onlineclass extends Course {
    private double platformfee;

    public Onlineclass(String name, int duration, int feePerWeek, double platformfee) {
        super(name, duration, feePerWeek);
        this.platformfee = platformfee;
    }

    @Override
    public double calculateFee() {
        return (duration * feePerWeek) + platformfee;
    }
}

class Offlineclass extends Course {
    private double materialfee;

    public Offlineclass(String name, int duration, int feePerWeek, double materialfee) {
        super(name, duration, feePerWeek);
        this.materialfee = materialfee;
    }

    @Override
    public double calculateFee() {
        return (duration * feePerWeek) + materialfee;
    }
}

public class CourseSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the course name:");
        String name = sc.nextLine();

        System.out.println("Enter the duration (weeks):");
        int duration = sc.nextInt();

        System.out.println("1. Course through Online");
        System.out.println("2. Course through Offline");
        int choice = sc.nextInt();

        Course c;

        if (choice == 1) {
            c = new Onlineclass(name, duration, 2000, 5000);
        } else {
            c = new Offlineclass(name, duration, 4000, 6000);
        }

        System.out.println("Course Details:");
        c.CourseDetails();
        System.out.println("Total Fee: " + c.calculateFee());

        sc.close();
    }
}