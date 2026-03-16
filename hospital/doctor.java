package hospital;
import java.util.Scanner;

public class doctor extends user {
  String specialization;
  String staffnumber;

  public void Adddoctor() {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Capture doctor information:");
    System.out.println("Enter your full name:");
    fullname = scanner.nextLine();
    System.out.println("Enter your specialization:");
    specialization = scanner.nextLine();
    System.out.println("Enter your staff number:");
    staffnumber = scanner.nextLine();
    System.out.println("Enter your gender:");
    gender = scanner.nextLine();
    displayDetails();
  }

  public void displayDetails() {
    System.out.println("Doctor Details:");
    System.out.println("Full Name: " + fullname);
    System.out.println("Specialization: " + specialization);
    System.out.println("Staff Number: " + staffnumber);
    System.out.println("Gender: " + gender);
  }
}