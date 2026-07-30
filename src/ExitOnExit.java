import java.util.Scanner;

class ExitOnExit {
   public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       while(true){
           System.out.println("Enter you command ");
           String command = input.next();
           if(command .equalsIgnoreCase("exit")){
               break;
           }
       }
       System.out.println("you have successfully exited !");
   }
}
