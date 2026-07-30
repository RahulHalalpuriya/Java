import java.util.Scanner;
class PasswordChecker {
    public static void main(String[] args){
        Scanner user = new Scanner (System.in);
        System.out.println("WELCOME");
        String password;
        do{
            System.out.println("please enter your password");
            password = user.next();
        }while(!isValidPassword(password));
        System.out.println("thanks for entering a valid password ! ");
    }
    public static boolean isValidPassword(String password){
        return password.length() > 6;
    }
}
