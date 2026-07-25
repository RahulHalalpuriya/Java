import java.util.Scanner;
class SumOddNum {
    public static void main(String[]args){
        System.out.println("Hii sir, How are you ! ");
        Scanner user = new Scanner (System.in);
        System.out.println("please, enter number which you want odd number : ");
        int num = user.nextInt();
        int print = oddNumber(num);
        System.out.println("Odd sum till "+num+" is : "+print);
    }
    public static int oddNumber(int num){
        int sum = 0;
        int i = 1;
        while(i <= num ){
            sum += i;
            i +=2;
        }

        return sum;
    }
}
