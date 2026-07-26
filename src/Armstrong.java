import java.util.Scanner;

class Armstrong {
     public static void main(String[] args) {
         Scanner user = new Scanner(System.in);
         System.out.println("Enter a number for check armstrong or not : ");
         int num = user.nextInt();
         boolean isPrint = isArmstrong(num);
         if (isPrint){
             System.out.println("Yes , its number is armstrong");
         }else{
             System.out.println("this number is not a armstrong");
         }
     }
     public static boolean isArmstrong(int num){

         int noDigits = noOfDigits(num);
         int numCopy = num;
         int finalCalculation= 0;
         while (num > 0) {
            int lastDigit = num % 10;
             num /= 10;
             finalCalculation += pow(lastDigit , noDigits);
         }
         return finalCalculation == numCopy;
     }
     public static int pow(int num1 , int num2 ){
         int result = 1;
         int i = 1;
         while(i <= num2){
             result *= num1;
             i++;
         }
         return result;
     }

     public static int noOfDigits(int num){
         int digits = 0;
         while (num > 0){
             digits++;
             num /= 10;
         }
         return digits;
     }
}
