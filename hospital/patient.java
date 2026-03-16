package hospital;
 import java.util.Scanner;
 public class patient extends user{
    String nationalID;
    Integer age;
    public void Addpatient() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Capture patient information:");
        System.out.println("Enter your full name;");
        fullname = scanner.nextLine();
        System.out.println("Enter your national ID:");
        nationalID = scanner.nextLine();
        System.out.println("Enter your age:");
        age = scanner.nextInt();
        System.out.println("Enter your gender:");
        gender = scanner.nextLine();
        displayDetails ();
    }
    public void displayDetails() {
        System.out.println("Full name: " + fullname);
        System.out.println("National ID: " + nationalID);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
    }
 }

