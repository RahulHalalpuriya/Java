import java.util.Scanner;

class AgeCheck{
  public  static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      System.out.println("welcome");
      int age = input.nextInt();

      if (age >= 60){
          System.out.println(" senior");
      } else if (age >= 20) {
          System.out.println("adult");
      } else if (age >= 13) {
          System.out.println("teen-ager");
      } else {
          System.out.println("child");
      }

  }
}