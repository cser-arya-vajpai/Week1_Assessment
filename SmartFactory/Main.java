package SmartFactory;


class Machine {

    // Static variable
    private static int machineCount = 0;

    // Non-static variables
    private int machineId;
    private String machineType;

    // Static initializer block
    static {
        System.out.println("Factory Monitoring System Started");
    }

    // Instance initializer block
    {
        System.out.println("Machine Object Created");
    }

    // Constructor
    public Machine(int machineId, String machineType) {
        this.machineId = machineId;
        this.machineType = machineType;
        machineCount++;
    }

    // Non-static display method
    public void display() {
        System.out.println(machineId + " " + machineType);
    }

    // Static method to get count
    public static int getMachineCount() {
        return machineCount;
    }
}

public class Main {
    public static void main(String[] args) {

        // Hardcoded data
        Machine m1 = new Machine(201, "CNC");
        Machine m2 = new Machine(202, "Robotic Arm");

        m1.display();
        m2.display();

        System.out.println("Total Machines: " + Machine.getMachineCount());
    }
}