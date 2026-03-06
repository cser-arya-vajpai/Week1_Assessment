package MobilePhoneBattery;


class MobilePhone {
    private int battery;

    public MobilePhone(int battery) {
        this.battery = battery;
    }

    public void charge(int amount) {
        battery += amount;
        if (battery > 100) {
            battery = 100;
        }
    }

    public void use(int amount) {
        battery -= amount;
        if (battery < 0) {
            battery = 0;
        }
    }

    public void display() {
        System.out.println("Battery Level: " + battery + "%");
    }
}

public class Main {
    public static void main(String[] args) {

        // Hardcoded Data
        int initialBattery = 50;
        int chargeAmount = 30;
        int usageAmount = 20;

        MobilePhone phone = new MobilePhone(initialBattery);

        phone.charge(chargeAmount);
        phone.use(usageAmount);
        phone.display();
    }
}