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

        // Echo inputs (implied by "Program echoes the inputs" in UC2 flow description,
        // though flow says "Program echoes the inputs", usually implies just taking
        // them is enough or debug print, but let's just proceed to next step or print
        // them if needed. The prompts sample output doesn't explicitly show echo back
        // of values, but the flow says "Program echoes the inputs". Wait, the sample
        // input/output in the prompt shows "Sample Input 1: ... Sample Output 1: Robot
        // Hazard Risk Score: ...". It does NOT show echoing inputs back in the final
        // output. However, UC2 goal is "Accept inputs... Flow 4. Program echoes the
        // inputs". I will assume this is for UC2 intermediate state only, or maybe just
        // accepting them is enough. I will add a simple print to satisfy "echoes" for
        // this UC, which will be replaced by calculation in UC3.)

        System.out.println("Arm Precision: " + armPrecision);
        System.out.println("Worker Density: " + workerDensity);
        System.out.println("Machinery State: " + machineryState);

        scanner.close();
    }
}
