import java.util.Scanner;

public class GuessNum {
    public static void main(String[] args) {
        Scanner user = new Scanner(System.in);
        System.out.println("WELCOME ! to the number gusseing game ");
        int num = 7;
        int guess;
        do {
            System.out.print("please, guess the number betweem 0 to 10 : ");
             guess = user.nextInt();
        }while(guess != num);
        System.out.println("you have successfully guessed the number  ");
        System.out.println("Number is " + num);
    }
}
