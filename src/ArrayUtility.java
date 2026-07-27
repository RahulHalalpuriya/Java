import java.util.Scanner;
public class ArrayUtility{
    public static int [] inputArray(){
        Scanner user = new Scanner (System.in);

        System.out.println("Please, Enter the number of elements: ");
        int size = user.nextInt();
        int []nums = new int [size];

        int i = 0;
        while (i < size ){
            System.out.println("Please, Enter a element no of array"+ (i+1)+ " : ");
            nums[i] = user.nextInt();
            i++;
        }
        return nums;
    }
}

