import java.util.Scanner;

public class Project_firstname_lastname
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        int policyNumber;
        String providerName;
        String firstName;
        String lastName;
        int age;
        String smokingStatus;
        double height;
        double weight;

        System.out.print("Please enter the Policy Number: ");
        policyNumber = keyboard.nextInt();
        keyboard.nextLine();

        System.out.print("\nPlease enter the Provider Name: ");
        providerName = keyboard.nextLine();

        System.out.print("\nPlease enter the Policyholder's First Name: ");
        firstName = keyboard.nextLine();

        System.out.print("\nPlease enter the Policyholder's Last Name: ");
        lastName = keyboard.nextLine();

        System.out.print("\nPlease enter the Policyholder's Age: ");
        age = keyboard.nextInt();
        keyboard.nextLine();

        System.out.print("\nPlease enter the Policyholder's Smoking Status (smoker/non-smoker): ");
        smokingStatus = keyboard.nextLine();

        System.out.print("\nPlease enter the Policyholder's Height (in inches): ");
        height = keyboard.nextDouble();

        System.out.print("\nPlease enter the Policyholder's Weight (in pounds): ");
        weight = keyboard.nextDouble();

        Policy policy = new Policy(policyNumber, providerName,
                                   firstName, lastName, age,
                                   smokingStatus, height, weight);

        System.out.println("\nPolicy Number: " + policy.getPolicyNumber());

        System.out.println("\nProvider Name: " + policy.getProviderName());

        System.out.println("\nPolicyholder's First Name: " + policy.getFirstName());

        System.out.println("\nPolicyholder's Last Name: " + policy.getLastName());

        System.out.println("\nPolicyholder's Age: " + policy.getAge());

        System.out.println("\nPolicyholder's Smoking Status: " + policy.getSmokingStatus());

        System.out.printf("\nPolicyholder's Height: %.1f inches%n",
                          policy.getHeight());

        System.out.printf("\nPolicyholder's Weight: %.1f pounds%n",
                          policy.getWeight());

        System.out.printf("\nPolicyholder's BMI: %.2f%n",
                          policy.getBMI());

        System.out.printf("\nPolicy Price: $%.2f%n",
                          policy.getPolicyPrice());

        keyboard.close();
    }
}