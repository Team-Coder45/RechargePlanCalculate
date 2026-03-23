package inheritance.medium.program;

// Parent Class (Base Class)
class RechargePlan {
    protected int planId;
    protected String planName;
    protected double baseCost;
    protected double finalCost;

    // Constructor to initialize common properties
    public RechargePlan(int planId, String planName, double baseCost) {
        this.planId = planId;
        this.planName = planName;
        this.baseCost = baseCost;
    }

    // Method to print final calculated cost
    public void printFinalCost() {
        IO.println("Final Cost: " + finalCost);
    }
}

// Child Class 1: TalkTime Plan (adds 5% extra to base cost)
class TalkTimePlan extends RechargePlan {

    public TalkTimePlan(int planId, String planName, double baseCost) {
        super(planId, planName, baseCost);

        // Calculate 5% extra charge
        double extraCharge = baseCost * (5 / 100.0);

        // Final cost = base cost + 5% extra
        finalCost = baseCost + extraCharge;
    }
}

// Child Class 2: Data Plan (adds 10% extra to base cost)
class DataPlan extends RechargePlan {

    public DataPlan(int planId, String planName, double baseCost) {
        super(planId, planName, baseCost);

        // Calculate 10% extra charge
        double extraCharge = baseCost * (10 / 100.0);

        // Final cost = base cost + 10% extra
        finalCost = baseCost + extraCharge;
    }
}

// Child Class 3: Unlimited Plan (adds fixed ₹199)
class UnlimitedPlan extends RechargePlan {

    public UnlimitedPlan(int planId, String planName, double baseCost) {
        super(planId, planName, baseCost);

        // Add fixed charge of 199
        finalCost = baseCost + 199;
    }
}

// Main Class (Execution Logic Class)
public class RechargePlanClaculate {

    public static void main(String[] args) {

        // Take number of plans as input
        int size = Integer.parseInt(IO.readln("Enter Size : "));

        // Loop to process multiple plans
        for (int i = 1; i <= size; i++) {

            // Taking inputs
            int planId = Integer.parseInt(IO.readln("Enter Your PlanID : "));
            String planName = IO.readln("Enter Your PlanName : ");

            // Remove extra spaces if any
            if (planName != null) {
                planName = planName.trim();
            }

            double baseCost = Double.parseDouble(IO.readln("Enter Your PlanCost : "));

            // Decide plan type using planName
            if (planName.equalsIgnoreCase("mini")) {

                // Create TalkTimePlan object
                TalkTimePlan tp = new TalkTimePlan(planId, planName, baseCost);
                tp.printFinalCost();

            } else if (planName.equalsIgnoreCase("NetPlus")) {

                // Create DataPlan object
                DataPlan dp = new DataPlan(planId, planName, baseCost);
                dp.printFinalCost();

            } else if (planName.equalsIgnoreCase("Max")) {

                // Create UnlimitedPlan object
                UnlimitedPlan up = new UnlimitedPlan(planId, planName, baseCost);
                up.printFinalCost();
            }
        }
        System.out.println("Jaga Bedhua peleipua");
    }
}