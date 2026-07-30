 import java.util.Scanner;
class LeastCmnMultiple {
    public static void main(String[] args) {
        System.out.println("hii sir !");
        Scanner user = new Scanner(System.in);
        System.out.println("Enter a two number for check least common multiple number : ");
        int num1 = user.nextInt();
        int num2 = user.nextInt();

        int callfnc = lcm(num1, num2);
        System.out.println(callfnc);

    }

    public static int lcm(int num1, int num2) {
        int i =1;
        while (true){
            int factor = num1* i;
            if(factor % num2 == 0){
                return factor;
            }
            i++;
        }
    }
}
