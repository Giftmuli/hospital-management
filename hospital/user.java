package hospital;
class user{
    public String fullname;
    public String gender;

    public void captureBasicinfo() {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Enter your full name:");
        fullname = sc.nextLine();
        System.out.println("Enter your gender:");
        gender = sc.nextLine();
    }
}