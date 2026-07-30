import java.util.Scanner;

class SwitchMethod{
    public static void main(String[] args){
        System.out.println(" WELCOME ");
        Scanner user = new Scanner(System.in);
        System.out.print(" Enter a month number : ");
        int num = user.nextInt();
        String youMonth = month(num);
        System.out.println( num + " no. month is : "+youMonth);

    }
    public static String month(int num){
        return switch(num){
            case 1 -> "January";
            case 2 -> "February";
            case 3 -> "March";
            case 4 -> "April";
            case 5 -> "May";
            case 6 -> "June";
            case 7 -> "July";
            case 8 -> "August";
            case 9 -> "September";
            case 10 -> "October";
            case 11 -> "November";
            case 12 -> "December";
            default -> "Sorry, no valid in Earth";
        };
    }
}
