class Person {
    String name;
    int age;
    int id;

    public Person(String name, int age, int id) {
        this.name = name;
        this.age = age;
        this.id = id;
    }

    public void details() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("ID: " + id);
    }
}

class Doctor extends Person {

    String specialization;

    public Doctor(String name, int age, int id, String specialization) {
        super(name, age, id);
        this.specialization = specialization;
    }

    public void diagnose() {
        System.out.println("Doctor is diagnosing the patient.");
    }
}

class Patient extends Person {

    String illness;

    public Patient(String name, int age, int id, String illness) {
        super(name, age, id);
        this.illness = illness;
    }

    public void admit() {
        System.out.println("Patient is admitted for " + illness + ".");
    }
}

public class hospital {

    public static void main(String[] args) {

        Doctor d = new Doctor("Dr. John", 50, 101, "Cardiologist");
        Patient p = new Patient("Alex", 30, 201, "Fever");

        System.out.println("Doctor Details:");
        d.details();
        System.out.println("Specialization: " + d.specialization);
        d.diagnose();

        System.out.println();

        System.out.println("Patient Details:");
        p.details();
        System.out.println("Illness: " + p.illness);
        p.admit();
    }
}