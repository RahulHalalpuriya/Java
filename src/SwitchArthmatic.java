import java.util.Scanner;

class SwitchArthmatic {
    public static void main (String[] args){
        System.out.println(" WELCOME ! ");
        Scanner user = new Scanner(System.in );
        System.out.print(" Enter a first number : ");
        int num1 = user.nextInt();
        System.out.print(" Enter a second number : ");
        int num2 = user.nextInt();
        System.out.print(" Now, Enter a operation type like = +, - ,*,/   :  ");
        String  sign = user.next();

        int result = switch (sign){
            case "+" -> num1 + num2;
            case "-" -> num1 - num2;
            case "*" -> num1 * num2;
            case "/" -> num1 / num2;
            default -> 0;
        };
        System.out.println(result );
    }
}
