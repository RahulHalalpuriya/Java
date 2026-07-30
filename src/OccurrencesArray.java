import java.util.Scanner;

class OccurrencesArray{
    public static void main (String[]args){
        Scanner user = new Scanner (System.in);
        int[] numArr = ArrayUtility.inputArray();
        System.out.println("Enter a number you want to find : ");
        int num = user.nextInt();
        int occurrences = noOfOccurrences(numArr , num);
        System.out.println("Your element was found "+occurrences+" times: ");
    }
    public static int noOfOccurrences (int[] numArr, int num){
        int i = 0;
        int occ=0;
        while(i < numArr.length){
            if(num == numArr[i]){
                occ++;
            }
            i++;
        }
        return occ;
    }
}
