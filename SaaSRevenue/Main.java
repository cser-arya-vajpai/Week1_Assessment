package SaaSRevenue;

class SaaSSubscription {

    // Base revenue based on tier
    private double getBaseRevenue(String tier) {
        switch (tier) {
            case "BASIC":
                return 3000;
            case "PRO":
                return 8000;
            case "ENTERPRISE":
                return 20000;
            default:
                return 0;
        }
    }

    // Addon revenue
    private double getAddonRevenue(String addon) {
        switch (addon) {
            case "STORAGE":
                return 2000;
            case "SUPPORT":
                return 5000;
            case "AI-MODULE":
                return 12000;
            default:
                return 0;
        }
    }

    // 1️⃣ Overload 1
    public double calculateRevenue(String tier) {
        return getBaseRevenue(tier);
    }

    // 2️⃣ Overload 2
    public double calculateRevenue(String tier, String[] addons) {
        double total = getBaseRevenue(tier);
        for (String addon : addons) {
            total += getAddonRevenue(addon);
        }
        return total;
    }

    // 3️⃣ Overload 3 (Full version)
    public double calculateRevenue(String tier, String[] addons, boolean yearly, int referrals) {

        double base = getBaseRevenue(tier);
        System.out.println("Base = " + (int) base);

        double addonTotal = 0;
        for (String addon : addons) {
            addonTotal += getAddonRevenue(addon);
        }

        System.out.println("Addons = 2000 + 12000 = " + (int) addonTotal);

        double subtotal = base + addonTotal;
        System.out.println("Subtotal = " + (int) subtotal);

        double discount = 0;
        if (yearly) {
            discount = subtotal * 0.15;
            System.out.println("Yearly discount = " + (int) discount);
            subtotal -= discount;
        }

        System.out.println("After discount = " + (int) subtotal);

        double referralBonus = referrals * 500;
        System.out.println("Referrals = +" + (int) referralBonus);

        double finalRevenue = subtotal + referralBonus;
        System.out.println("Final Revenue = " + (int) finalRevenue);

        return finalRevenue;
    }
}

public class Main {
    public static void main(String[] args) {

        // Hardcoded data
        String tier = "PRO";
        String[] addons = {"STORAGE", "AI-MODULE"};
        boolean yearly = true;
        int referrals = 4;

        SaaSSubscription subscription = new SaaSSubscription();
        subscription.calculateRevenue(tier, addons, yearly, referrals);
    }
}