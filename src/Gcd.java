import java.util.Scanner;
class Gcd {
   public static void main(String[] args) {
       Scanner user = new Scanner (System.in);
       System.out.println("hii sir !");
       System.out.println("Enter a two number for Greatest common divisor");
       int num1 = user.nextInt();
       int num2 = user.nextInt();
       int callFnc = gcd(num1 , num2);
       System.out.println(callFnc);
    }
    public static int gcd(int num1, int num2){
       int gcd =1;
       int i = 2;
       int least = least(num1, num2);
       while(i <= least){
           if(num1 % i== 0 && num2 % i == 0){
               gcd = i;
           }
           i++;
       }
       return gcd;
    }
    public static int least (int num1, int num2){
       if(num1 < num2){
           return num1;
       } else {
           return num2;
       }
    }
}
