import java.util.Scanner;
class Table{
    public  static void main() {
        System.out.println("Hii sir, How are you!");
        Scanner input = new Scanner (System.in);
        System.out.println("Please, Enter a number which table want you : ");
        int num = input.nextInt();
        printTable(num);
    }
    public static void printTable(int num){
        int i = 1;
        while(i <= 10){
            System.out.println(num+" x "+i+" =" + num * i);
            i++;
        }
    }
}