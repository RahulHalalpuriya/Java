package exception;
import java.util.Scanner;

class ExceptionHandle {
    public static void main(String[] args){
        Scanner user = new Scanner (System.in);
        System.out.println("WELCOME ");
        System.out.print("Enter a first number : ");
        int first = user.nextInt();
        System.out.print("Now, second: ");
        int second = user.nextInt();


        try{
            int result = first / second;
            System.out.printf("Result is %d", result);
        } catch (ArithmeticException exc){
           if (exc.getMessage().equals("/ by zero")){
               System.out.println("Divide by zero occurred.");
           }else {
               throw exc;
           }
        }
    }
}
