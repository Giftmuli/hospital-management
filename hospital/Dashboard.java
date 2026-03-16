package hospital;
import java.util.Scanner;
public class Dashboard {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the Hospital Management System");
    

    System.out.println("1) Patient management");
    System.out.println("2) Doctor management");
    System.out.println("Enter your choice:");
     int choice = input.nextInt();

    if (choice==1) {
        patient patient = new patient();
        patient.Addpatient();
        patient.displayDetails();
    } else if (choice==2) {
        doctor doctor = new doctor();
        doctor.Adddoctor();
        doctor.displayDetails();
    }
}
}
