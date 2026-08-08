import java.util.Scanner;
class VarArgs {
   public static void main(String... args) {
       System.out.println(concatenate("rahul"));
       System.out.println(concatenate("dahiya"));
       System.out.println(concatenate("rahul", "rahul"));
    }
    public static String concatenate(String ...strs){
       StringBuilder sb = new StringBuilder();
       for (String str : strs){
           sb.append(str).append(" ");
       }
       return sb.toString();
    }
}
