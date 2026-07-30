import java.util.Scanner;

class NestedTernary {
    public static void main(String[] args) {
        Scanner user = new Scanner(System.in);
        System.out.println(" Welcome to Student Score !\n");
        System.out.print("Please enter your marks : ");
        int marks = user.nextInt();
        String score = marks > 80 ? "High" : (marks > 50 ? "Moderate" : "Low");
        System.out.println("Your category is : " + score);
    }
}
