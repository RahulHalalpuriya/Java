import java.util.Scanner;

class MinimumTernary {
    public static void main (String[] args){
        Scanner user = new Scanner(System.in);
        System.out.println("enter a two number for check minimum number ");
        int num1 = user.nextInt();
        int num2 = user.nextInt();
        MinimumTernary obj = new MinimumTernary();
         int minimum = obj.checkMin(num1, num2);
        System.out.println("minimum number is :"+ minimum);
        }
        public int checkMin(int num1, int num2 ){
        return num1 < num2 ? num1 : num2;
        }
    }

