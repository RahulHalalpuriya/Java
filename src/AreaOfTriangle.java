import java.util.Scanner;
class AreaOfTriangle {
    public static void main(String []args){
        Scanner user= new Scanner(System.in);
        System.out.println("please enter a height and base of triangle: ");
        int height= user.nextInt();
        int base= user.nextInt();

        double  area= 0.5* base* height;
        System.out.println("area of triangle "+area+ "cm");
    }
}

