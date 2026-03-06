package CompanyStaffRoles;

class Person {
    private String name;

    public Person(String name) {
        this.name = name;
        System.out.println("Person created");
    }

    public String getName() {
        return name;
    }
}

class Employee extends Person {
    private int id;

    public Employee(String name, int id) {
        super(name);
        this.id = id;
        System.out.println("Employee created");
    }

    public int getId() {
        return id;
    }
}

class Developer extends Employee {

    public Developer(String name, int id) {
        super(name, id);
    }

    public void work() {
        System.out.println(getName() + " (ID " + getId() + ") is writing code");
    }
}

class Tester extends Employee {

    public Tester(String name, int id) {
        super(name, id);
    }

    public void work() {
        System.out.println(getName() + " (ID " + getId() + ") is testing software");
    }
}

public class Main {
    public static void main(String[] args) {

        Developer dev = new Developer("Arjun", 201);
        Tester tester = new Tester("Meena", 202);

        dev.work();
        tester.work();
    }
}