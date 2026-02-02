import java.util.Scanner;

public class FactoryRobotHazardAnalyzer {
    public static void main(String[] args) {
        System.out.println("Factory Robot Hazard Analyzer");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Arm Precision (0.0 - 1.0):");
        double armPrecision = scanner.nextDouble();

        System.out.println("Enter Worker Density (1 - 20):");
        int workerDensity = scanner.nextInt();

        System.out.println("Enter Machinery State (Worn/Faulty/Critical):");
        String machineryState = scanner.next();

        double risk = calculateHazardRisk(armPrecision, workerDensity, machineryState);
        System.out.println("Robot Hazard Risk Score: " + risk);

        scanner.close();
    }

    public static double calculateHazardRisk(double armPrecision, int workerDensity, String machineryState) {
        if (armPrecision < 0.0 || armPrecision > 1.0) {
            System.out.println("Error: Arm precision must be 0.0-1.0");
            return 0.0;
        } else if (workerDensity < 1 || workerDensity > 20) {
            System.out.println("Error: Worker density must be 1-20");
            return 0.0;
        } else if (!machineryState.equals("Worn") && !machineryState.equals("Faulty")
                && !machineryState.equals("Critical")) {
            System.out.println("Error: Unsupported machinery state");
            return 0.0;
        } else {
            double machineRiskFactor = 0.0;
            switch (machineryState) {
                case "Worn":
                    machineRiskFactor = 1.3;
                    break;
                case "Faulty":
                    machineRiskFactor = 2.0;
                    break;
                case "Critical":
                    machineRiskFactor = 3.0;
                    break;
            }

            return ((1.0 - armPrecision) * 15.0) + (workerDensity * machineRiskFactor);
        }
    }
}
