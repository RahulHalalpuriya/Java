import java.util.Scanner;
class Patterns {
    public static void main(String[] args) {
        Scanner user = new Scanner(System.in);
        System.out.println("enter a number, how many rows do you need to print ");
        int num = user.nextInt();
        pattern(num);
        System.out.println();
        pattern2(num);
        System.out.println();
        pattern3(num);
    }

    public static void pattern(int num) {
        int rows = 0;
        while (rows < num) {
//            System.out.print("* ");
            int i = 0;
            while (i <= rows) {
                System.out.print("* ");
                i++;
            }
            System.out.println();
            rows++;
        }
    }

    public static void pattern2(int num) {
        int rows = num;
        while (rows > 0) {
            int i = 0;
            while (i < rows) {
                System.out.print("* ");
                i++;
            }
            System.out.println();
            rows--;
        }
    }

    public static void pattern3(int num) {
        int rows = num;
        while (rows > 0) {
            int j = 0;
            while (j < rows-1){
                System.out.print(" ");
                j++;
            }
            int i = 0;
            while (i <= (num - rows)){
                System.out.print("* ");
                i++;
            }
            System.out.println();
            rows--;
        }
    }
}
